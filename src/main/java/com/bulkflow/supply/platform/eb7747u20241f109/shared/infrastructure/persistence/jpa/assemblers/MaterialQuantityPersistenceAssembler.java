package com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.assemblers;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.embeddables.MaterialQuantityPersistenceEmbeddable;

public final class MaterialQuantityPersistenceAssembler {
    private MaterialQuantityPersistenceAssembler() {}
    public static MaterialQuantity toDomainFromPersistence(MaterialQuantityPersistenceEmbeddable value) {
        return new MaterialQuantity(value.getAmount(), value.getUnit());
    }
    public static MaterialQuantityPersistenceEmbeddable toPersistenceFromDomain(MaterialQuantity value) {
        return new MaterialQuantityPersistenceEmbeddable(value.amount(), value.unit());
    }
}