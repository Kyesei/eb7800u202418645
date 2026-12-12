package com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Schema(description = "Supply order creation request payload")
public record RegisterSupplyOrderResource(
        @Schema(example = "1")
        @NotNull Long stationId,

        @Schema(example = "AGR456")
        @NotBlank String farmCode,

        @Valid
        @NotNull WaterVolumeResource requestedVolume,

        @Schema(example = "2026-12-01 07:00:00", type = "string")
        @NotNull
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt
) {
}