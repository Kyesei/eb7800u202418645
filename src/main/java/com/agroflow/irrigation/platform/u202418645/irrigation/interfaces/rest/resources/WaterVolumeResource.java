package com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Water volume representation")
public record WaterVolumeResource(
        @Schema(example = "18.50")
        @NotNull BigDecimal amount,

        @Schema(example = "M3", allowableValues = {"M3", "L"})
        @NotBlank String unit
) {
}