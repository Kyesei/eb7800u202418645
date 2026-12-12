package com.agroflow.irrigation.platform.u202418645.irrigation.application.commands;

import com.agroflow.irrigation.platform.u202418645.shared.domain.model.valueobjects.WaterVolume;

import java.time.LocalDateTime;

public record RegisterSupplyOrderCommand(
        Long stationId,
        String farmCode,
        WaterVolume requestedVolume,
        LocalDateTime requestedAt) {
}