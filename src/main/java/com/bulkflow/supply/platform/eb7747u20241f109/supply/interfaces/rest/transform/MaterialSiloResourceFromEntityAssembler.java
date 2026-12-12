package com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.transform;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.resources.MaterialSiloResource;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.transform.MaterialQuantityResourceAssembler;

public final class MaterialSiloResourceFromEntityAssembler {
    private MaterialSiloResourceFromEntityAssembler() {}
    public static MaterialSiloResource toResourceFromEntity(MaterialSilo silo) {
        return new MaterialSiloResource(silo.getId(), silo.getSiloCode(), silo.getLocationCode(),
                MaterialQuantityResourceAssembler.toResourceFromValueObject(silo.getAvailableQuantity()),
                silo.getActiveOrderId(), silo.getSiloStatus());
    }
}