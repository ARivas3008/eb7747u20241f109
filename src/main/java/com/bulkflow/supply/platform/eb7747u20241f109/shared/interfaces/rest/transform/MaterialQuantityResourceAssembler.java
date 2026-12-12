package com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.transform;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialUnit;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.resources.MaterialQuantityResource;

public final class MaterialQuantityResourceAssembler {
    private MaterialQuantityResourceAssembler() {}
    public static MaterialQuantity toValueObjectFromResource(MaterialQuantityResource resource) {
        if (resource == null || resource.unit() == null)
            throw new IllegalArgumentException("quantity.invalid");
        MaterialUnit unit;
        try { unit = MaterialUnit.valueOf(resource.unit()); }
        catch (IllegalArgumentException exception) { throw new IllegalArgumentException("quantity.invalid"); }
        return new MaterialQuantity(resource.amount(), unit);
    }
    public static MaterialQuantityResource toResourceFromValueObject(MaterialQuantity quantity) {
        return new MaterialQuantityResource(quantity.amount(), quantity.unit().name());
    }
}