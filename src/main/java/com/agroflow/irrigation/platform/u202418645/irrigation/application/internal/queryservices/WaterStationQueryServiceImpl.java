package com.agroflow.irrigation.platform.u202418645.irrigation.application.internal.queryservices;

import com.agroflow.irrigation.platform.u202418645.irrigation.application.queries.GetAllWaterStationsQuery;
import com.agroflow.irrigation.platform.u202418645.irrigation.application.queryservices.WaterStationQueryService;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.repositories.WaterStationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WaterStationQueryServiceImpl implements WaterStationQueryService {

    private final WaterStationRepository waterStationRepository;

    public WaterStationQueryServiceImpl(WaterStationRepository waterStationRepository) {
        this.waterStationRepository = waterStationRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<WaterStation> handle(GetAllWaterStationsQuery query) {
        return waterStationRepository.findAll();
    }
}