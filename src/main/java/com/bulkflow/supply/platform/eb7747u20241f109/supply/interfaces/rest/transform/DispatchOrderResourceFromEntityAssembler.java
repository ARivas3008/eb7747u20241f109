package com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.DispatchOrder;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.resources.DispatchOrderResource;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.transform.MaterialQuantityResourceAssembler;
import java.time.format.DateTimeFormatter;

public final class DispatchOrderResourceFromEntityAssembler {
    private DispatchOrderResourceFromEntityAssembler() {}
    public static DispatchOrderResource toResourceFromEntity(DispatchOrder order) {
        return new DispatchOrderResource(order.getId(), order.getSiloId(), order.getProductionLineCode(),
                MaterialQuantityResourceAssembler.toResourceFromValueObject(order.getRequestedQuantity()),
                order.getRequestedAt().format(DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss")), order.getDispatchStatus());
    }
}