package com.agroflow.irrigation.platform.u202418645.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u202418645.irrigation.application.commands.SeedWaterStationsCommand;

public interface WaterStationCommandService {
    void handle(SeedWaterStationsCommand command);
}