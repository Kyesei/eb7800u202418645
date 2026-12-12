package com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.valueobjects.OrderStatus;
import com.agroflow.irrigation.platform.u202418645.shared.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;
import java.util.regex.Pattern;

@Getter
public class SupplyOrder {

    private static final Pattern FARM_CODE_PATTERN = Pattern.compile("^[A-Z]{3}\\d{3}$");
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private Long id;
    private Long stationId;
    private String farmCode;
    private WaterVolume requestedVolume;
    private OrderStatus orderStatus;
    private LocalDateTime requestedAt;

    public SupplyOrder(
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            LocalDateTime requestedAt) {
        if (stationId == null || stationId <= 0) {
            throw new IllegalArgumentException("Station id must be positive.");
        }
        if (farmCode == null || !FARM_CODE_PATTERN.matcher(farmCode).matches()) {
            throw new IllegalArgumentException("Farm code must match format AAA999.");
        }
        if (requestedVolume == null || requestedVolume.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Requested volume must be greater than zero.");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("Requested date and time is required.");
        }
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("Requested date and time cannot be in the future.");
        }

        this.stationId = stationId;
        this.farmCode = farmCode;
        this.requestedVolume = requestedVolume;
        this.orderStatus = OrderStatus.PENDING;
        this.requestedAt = requestedAt;
    }

    public static SupplyOrder reconstitute(
            Long id,
            Long stationId,
            String farmCode,
            WaterVolume requestedVolume,
            OrderStatus orderStatus,
            LocalDateTime requestedAt) {
        var order = new SupplyOrder();
        order.id = id;
        order.stationId = Objects.requireNonNull(stationId);
        order.farmCode = Objects.requireNonNull(farmCode);
        order.requestedVolume = Objects.requireNonNull(requestedVolume);
        order.orderStatus = Objects.requireNonNull(orderStatus);
        order.requestedAt = Objects.requireNonNull(requestedAt);
        return order;
    }

    private SupplyOrder() {
    }
}