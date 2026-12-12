package com.agroflow.irrigation.platform.u202418645.irrigation.application.internal.eventhandlers;

import com.agroflow.irrigation.platform.u202418645.irrigation.application.commands.SeedWaterStationsCommand;
import com.agroflow.irrigation.platform.u202418645.irrigation.application.commandservices.WaterStationCommandService;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class ApplicationReadyEventHandler {

    private final WaterStationCommandService waterStationCommandService;

    public ApplicationReadyEventHandler(WaterStationCommandService waterStationCommandService) {
        this.waterStationCommandService = waterStationCommandService;
    }

    @EventListener
    public void on(ApplicationReadyEvent event) {
        waterStationCommandService.handle(new SeedWaterStationsCommand());
    }
}