package com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.entities.WaterStationPersistenceEntity;
import com.agroflow.irrigation.platform.u202418645.shared.domain.model.valueobjects.WaterVolume;

public final class WaterStationPersistenceAssembler {

    private WaterStationPersistenceAssembler() {
    }

    public static WaterStation toDomainFromPersistence(WaterStationPersistenceEntity entity) {
        if (entity == null) return null;
        var volume = new WaterVolume(
                entity.getAvailableVolume().getAmount(),
                entity.getAvailableVolume().getUnit()
        );
        return WaterStation.reconstitute(
                entity.getId(),
                entity.getStationCode(),
                entity.getLocationCode(),
                volume,
                entity.getActiveOrderId()
        );
    }

    public static WaterStationPersistenceEntity toPersistenceFromDomain(WaterStation domain) {
        if (domain == null) return null;
        var entity = new WaterStationPersistenceEntity();
        if (domain.getId() != null) {
            entity.setId(domain.getId());
        }
        entity.setStationCode(domain.getStationCode());
        entity.setLocationCode(domain.getLocationCode());
        entity.setAvailableVolume(new WaterVolumeEmbeddable(
                domain.getAvailableVolume().amount(),
                domain.getAvailableVolume().unit()
        ));
        entity.setActiveOrderId(domain.getActiveOrderId());
        return entity;
    }
}