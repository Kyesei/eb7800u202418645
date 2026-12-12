package com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources.WaterStationResource;
import com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources.WaterVolumeResource;

public final class WaterStationResourceFromEntityAssembler {

    private WaterStationResourceFromEntityAssembler() {
    }

    public static WaterStationResource toResourceFromEntity(WaterStation entity) {
        var volumeResource = new WaterVolumeResource(
                entity.getAvailableVolume().amount(),
                entity.getAvailableVolume().unit()
        );
        return new WaterStationResource(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                volumeResource,
                entity.getActiveOrderId(),
                entity.getStationStatus()
        );
    }
}