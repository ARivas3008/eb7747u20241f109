package com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.embeddables.MaterialQuantityPersistenceEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "material_silo")
@Getter
@Setter
public class MaterialSiloPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true, length = 9)
    private String siloCode;
    @Column(nullable = false)
    private String locationCode;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_unit", nullable = false, length = 3))
    })
    private MaterialQuantityPersistenceEmbeddable availableQuantity;
    private Long activeOrderId;
    @Version
    private Long version;
}