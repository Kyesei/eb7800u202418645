package com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources.SupplyOrderResource;
import com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources.WaterVolumeResource;

public final class SupplyOrderResourceFromEntityAssembler {

    private SupplyOrderResourceFromEntityAssembler() {
    }

    public static SupplyOrderResource toResourceFromEntity(SupplyOrder entity) {
        var volumeResource = new WaterVolumeResource(
                entity.getRequestedVolume().amount(),
                entity.getRequestedVolume().unit()
        );
        return new SupplyOrderResource(
                entity.getId(),
                entity.getStationId(),
                entity.getFarmCode(),
                volumeResource,
                entity.getRequestedAt(),
                entity.getOrderStatus().name()
        );
    }
}