package com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.commands.CreateDispatchOrderCommand;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.transform.MaterialQuantityResourceAssembler;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class CreateDispatchOrderCommandFromResourceAssembler {
    private CreateDispatchOrderCommandFromResourceAssembler() {}
    public static CreateDispatchOrderCommand toCommandFromResource(CreateDispatchOrderResource resource) {
        if (resource == null || resource.requestedAt() == null ||
                !resource.requestedAt().matches("[0-9]{4}-[0-9]{2}-[0-9]{2} [0-9]{2}:[0-9]{2}:[0-9]{2}"))
            throw new IllegalArgumentException("order.date");
        try {
            var date = LocalDateTime.parse(resource.requestedAt(),
                    DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT));
            if (date.getYear() < 1000) throw new IllegalArgumentException("order.date");
            return new CreateDispatchOrderCommand(resource.siloId(), resource.productionLineCode(),
                    MaterialQuantityResourceAssembler.toValueObjectFromResource(resource.requestedQuantity()), date);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("order.date", exception);
        }
    }
}