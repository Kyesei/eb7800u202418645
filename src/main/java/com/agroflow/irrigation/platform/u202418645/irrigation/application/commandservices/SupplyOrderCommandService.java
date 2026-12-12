package com.agroflow.irrigation.platform.u202418645.irrigation.application.commandservices;

import com.agroflow.irrigation.platform.u202418645.irrigation.application.commands.RegisterSupplyOrderCommand;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202418645.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202418645.shared.application.result.Result;

public interface SupplyOrderCommandService {
    Result<SupplyOrder, ApplicationError> handle(RegisterSupplyOrderCommand command);
}