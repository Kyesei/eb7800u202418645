package com.agroflow.irrigation.platform.u202418645.irrigation.application.internal.commandservices;

import com.agroflow.irrigation.platform.u202418645.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.u202418645.irrigation.application.commandservices.WaterStationCommandService;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202418645.shared.domain.model.valueobjects.WaterVolume;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class WaterStationCommandServiceImpl implements WaterStationCommandService {

    private final WaterStationRepository waterStationRepository;

    public WaterStationCommandServiceImpl(WaterStationRepository waterStationRepository) {
        this.waterStationRepository = waterStationRepository;
    }

    @Override
    @Transactional
    public void handle(SeedWaterStationsCommand command) {
        if (waterStationRepository.count() > 0) {
            return;
        }
        var initialStations = List.of(
                new WaterStation("AF-310001", "ICA01", new WaterVolume(new BigDecimal("75.00"), "M3")),
                new WaterStation("AF-310002", "ICA02", new WaterVolume(new BigDecimal("95000.00"), "L")),
                new WaterStation("AF-310003", "ICA03", new WaterVolume(new BigDecimal("0.00"), "M3")),
                new WaterStation("AF-310004", "ICA04", new WaterVolume(new BigDecimal("42.75"), "M3"))
        );
        initialStations.forEach(waterStationRepository::save);
    }
}