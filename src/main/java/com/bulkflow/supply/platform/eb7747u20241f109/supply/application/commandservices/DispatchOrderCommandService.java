package com.bulkflow.supply.platform.eb7747u20241f109.supply.application.commandservices.;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.application.result.ApplicationError;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.application.result.Result;

public interface DispatchOrderCommandService {
    Result<DispatchOrder, ApplicationError> handle(CreateDispatchOrderCommand command);
}