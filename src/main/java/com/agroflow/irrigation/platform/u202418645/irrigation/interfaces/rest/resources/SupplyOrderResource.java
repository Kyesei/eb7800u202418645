package com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Supply order response payload")
public record SupplyOrderResource(
        @Schema(example = "1") Long id,
        @Schema(example = "1") Long stationId,
        @Schema(example = "AGR456") String farmCode,
        WaterVolumeResource requestedVolume,
        @Schema(example = "2026-12-01 07:00:00", type = "string")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt,
        @Schema(example = "PENDING") String orderStatus
) {
}