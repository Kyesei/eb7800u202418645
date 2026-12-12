package com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.assemblers;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.entities.SupplyOrderPersistenceEntity;
import com.agroflow.irrigation.platform.u202418645.shared.domain.model.valueobjects.WaterVolume;

public final class SupplyOrderPersistenceAssembler {

    private SupplyOrderPersistenceAssembler() {
    }

    public static SupplyOrder toDomainFromPersistence(SupplyOrderPersistenceEntity entity) {
        if (entity == null) return null;
        var volume = new WaterVolume(
                entity.getRequestedVolume().getAmount(),
                entity.getRequestedVolume().getUnit()
        );
        return SupplyOrder.reconstitute(
                entity.getId(),
                entity.getStationId(),
                entity.getFarmCode(),
                volume,
                entity.getOrderStatus(),
                entity.getRequestedAt()
        );
    }

    public static SupplyOrderPersistenceEntity toPersistenceFromDomain(SupplyOrder domain) {
        if (domain == null) return null;
        var entity = new SupplyOrderPersistenceEntity();
        if (domain.getId() != null) {
            entity.setId(domain.getId());
        }
        entity.setStationId(domain.getStationId());
        entity.setFarmCode(domain.getFarmCode());
        entity.setRequestedVolume(new WaterVolumeEmbeddable(
                domain.getRequestedVolume().amount(),
                domain.getRequestedVolume().unit()
        ));
        entity.setOrderStatus(domain.getOrderStatus());
        entity.setRequestedAt(domain.getRequestedAt());
        return entity;
    }
}