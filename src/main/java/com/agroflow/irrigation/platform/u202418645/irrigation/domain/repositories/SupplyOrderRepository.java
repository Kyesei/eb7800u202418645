package com.agroflow.irrigation.platform.u202418645.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.SupplyOrder;

public interface SupplyOrderRepository {
    SupplyOrder save(SupplyOrder supplyOrder);
}