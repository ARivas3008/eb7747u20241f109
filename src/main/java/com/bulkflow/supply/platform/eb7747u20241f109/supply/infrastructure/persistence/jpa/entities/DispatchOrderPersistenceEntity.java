package com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.entities;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.embeddables.MaterialQuantityPersistenceEmbeddable;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.valueobjects.DispatchStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Table(name = "dispatch_order")
@Getter
@Setter
public class DispatchOrderPersistenceEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long siloId;
    @Column(nullable = false, length = 6)
    private String productionLineCode;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_unit", nullable = false, length = 3))
    })
    private MaterialQuantityPersistenceEmbeddable requestedQuantity;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private DispatchStatus dispatchStatus;
    @Column(nullable = false)
    private LocalDateTime requestedAt;
}