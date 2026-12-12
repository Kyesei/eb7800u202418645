package com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.entities;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.embeddables.WaterVolumeEmbeddable;
import com.agroflow.irrigation.platform.u202418645.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "supply_orders")
@Getter
@Setter
@NoArgsConstructor
public class SupplyOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false, length = 6)
    private String farmCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_volume_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_volume_unit", nullable = false, length = 3))
    })
    private WaterVolumeEmbeddable requestedVolume;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}