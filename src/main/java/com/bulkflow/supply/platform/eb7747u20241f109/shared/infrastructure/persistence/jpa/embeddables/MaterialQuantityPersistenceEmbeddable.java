package com.bulkflow.supply.platform.eb7747u20241f109.shared.infrastructure.persistence.jpa.embeddables;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialUnit;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaterialQuantityPersistenceEmbeddable {
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private MaterialUnit unit;
}