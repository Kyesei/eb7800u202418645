package com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202418645.irrigation.application.commands.RegisterSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202418645.irrigation.interfaces.rest.resources.RegisterSupplyOrderResource;
import com.agroflow.irrigation.platform.u202418645.shared.domain.model.valueobjects.WaterVolume;

public final class RegisterSupplyOrderCommandFromResourceAssembler {

    private RegisterSupplyOrderCommandFromResourceAssembler() {
    }

    public static RegisterSupplyOrderCommand toCommandFromResource(RegisterSupplyOrderResource resource) {
        var volume = new WaterVolume(
                resource.requestedVolume().amount(),
                resource.requestedVolume().unit()
        );
        return new RegisterSupplyOrderCommand(
                resource.stationId(),
                resource.farmCode(),
                volume,
                resource.requestedAt()
        );
    }
}