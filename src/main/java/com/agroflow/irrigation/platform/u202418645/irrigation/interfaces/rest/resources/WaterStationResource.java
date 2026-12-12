package com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Water station response payload")
public record WaterStationResource(
        @Schema(example = "1") Long id,
        @Schema(example = "AF-310001") String stationCode,
        @Schema(example = "ICA01") String locationCode,
        WaterVolumeResource availableVolume,
        @Schema(example = "1", nullable = true) Long activeOrderId,
        @Schema(example = "AVAILABLE", allowableValues = {"AVAILABLE", "UNAVAILABLE"}) String stationStatus
) {
}