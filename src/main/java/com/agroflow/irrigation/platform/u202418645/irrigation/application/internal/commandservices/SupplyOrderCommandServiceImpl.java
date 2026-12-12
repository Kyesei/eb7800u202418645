package com.agroflow.irrigation.platform.u202418645.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u202418645.irrigation.application.commands.RegisterSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202418645.irrigation.application.commandservices.SupplyOrderCommandService;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202418645.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202418645.shared.application.result.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SupplyOrderCommandServiceImpl implements SupplyOrderCommandService {

    private final WaterStationRepository waterStationRepository;
    private final SupplyOrderRepository supplyOrderRepository;

    public SupplyOrderCommandServiceImpl(
            WaterStationRepository waterStationRepository,
            SupplyOrderRepository supplyOrderRepository) {
        this.waterStationRepository = waterStationRepository;
        this.supplyOrderRepository = supplyOrderRepository;
    }

    @Override
    @Transactional
    public Result<SupplyOrder, ApplicationError> handle(RegisterSupplyOrderCommand command) {
        var order = new SupplyOrder(
                command.stationId(),
                command.farmCode(),
                command.requestedVolume(),
                command.requestedAt()
        );

        var stationOpt = waterStationRepository.findById(command.stationId());
        if (stationOpt.isEmpty()) {
            return Result.failure(ApplicationError.notFound(
                    "WaterStation",
                    "Water station with id " + command.stationId() + " was not found."
            ));
        }
        var waterStation = stationOpt.get();

        if (!waterStation.isEligibleForSupply()) {
            return Result.failure(ApplicationError.conflict(
                    "WaterStation",
                    "Water station is unavailable."
            ));
        }

        if (!waterStation.getAvailableVolume().unit().equals(command.requestedVolume().unit())) {
            return Result.failure(ApplicationError.businessRuleViolation(
                    "Requested volume unit does not match water station unit."
            ));
        }

        if (waterStation.getAvailableVolume().amount().compareTo(command.requestedVolume().amount()) < 0) {
            return Result.failure(ApplicationError.businessRuleViolation(
                    "Insufficient available water volume."
            ));
        }

        var savedOrder = supplyOrderRepository.save(order);
        waterStation.assignOrder(savedOrder.getId(), savedOrder.getRequestedVolume());
        waterStationRepository.save(waterStation);
        return Result.success(savedOrder);
    }
}