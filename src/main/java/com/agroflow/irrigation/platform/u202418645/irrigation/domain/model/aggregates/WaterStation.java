package com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates;

import com.agroflow.irrigation.platform.u202418645.shared.domain.model.valueobjects.WaterVolume;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.regex.Pattern;

@Getter
public class WaterStation {

    private static final Pattern STATION_CODE_PATTERN = Pattern.compile("^AF-\\d{6}$");

    private Long id;
    private String stationCode;
    private String locationCode;
    private WaterVolume availableVolume;
    private Long activeOrderId;

    public WaterStation(String stationCode, String locationCode, WaterVolume availableVolume) {
        if (stationCode == null || !STATION_CODE_PATTERN.matcher(stationCode).matches()) {
            throw new IllegalArgumentException("Station code must match format AF-XXXXXX.");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code is required.");
        }
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableVolume = Objects.requireNonNull(availableVolume, "Available volume is required.");
        this.activeOrderId = null;
    }

    public static WaterStation reconstitute(
            Long id,
            String stationCode,
            String locationCode,
            WaterVolume availableVolume,
            Long activeOrderId) {
        var station = new WaterStation(stationCode, locationCode, availableVolume);
        station.id = id;
        station.activeOrderId = activeOrderId;
        return station;
    }

    public String getStationStatus() {
        boolean hasPositiveVolume = availableVolume.amount().compareTo(BigDecimal.ZERO) > 0;
        return (hasPositiveVolume && activeOrderId == null) ? "AVAILABLE" : "UNAVAILABLE";
    }

    public boolean isEligibleForSupply() {
        return "AVAILABLE".equals(getStationStatus());
    }

    public void assignOrder(Long orderId, WaterVolume requestedVolume) {
        Objects.requireNonNull(orderId, "Order id is required.");
        Objects.requireNonNull(requestedVolume, "Requested volume is required.");
        if (!isEligibleForSupply()) {
            throw new IllegalStateException("Water station is unavailable.");
        }
        this.availableVolume = this.availableVolume.subtract(requestedVolume);
        this.activeOrderId = orderId;
    }
}