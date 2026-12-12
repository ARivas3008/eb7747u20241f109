package com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.valueobjects.DispatchStatus;
import lombok.Getter;
import java.time.LocalDateTime;
import java.time.ZoneId;

@Getter
public class DispatchOrder extends AbstractDomainAggregateRoot<DispatchOrder> {
    private final Long id;
    private final Long siloId;
    private final String productionLineCode;
    private final MaterialQuantity requestedQuantity;
    private final DispatchStatus dispatchStatus;
    private final LocalDateTime requestedAt;

    public DispatchOrder(Long siloId, String productionLineCode, MaterialQuantity requestedQuantity,
                         LocalDateTime requestedAt) {
        this(null, siloId, productionLineCode, requestedQuantity, DispatchStatus.PENDING, requestedAt);
        if (requestedAt.isAfter(LocalDateTime.now(ZoneId.of("America/Lima"))))
            throw new IllegalArgumentException("order.future");
    }

    private DispatchOrder(Long id, Long siloId, String productionLineCode, MaterialQuantity requestedQuantity,
                          DispatchStatus dispatchStatus, LocalDateTime requestedAt) {
        if (siloId == null || siloId <= 0 || productionLineCode == null ||
                !productionLineCode.matches("[A-Z]{3}[0-9]{3}") || requestedQuantity == null ||
                requestedQuantity.amount().signum() <= 0 || dispatchStatus == null || requestedAt == null)
            throw new IllegalArgumentException("order.invalid");
        this.id = id;
        this.siloId = siloId;
        this.productionLineCode = productionLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = dispatchStatus;
        this.requestedAt = requestedAt;
    }

    public static DispatchOrder reconstitute(Long id, Long siloId, String productionLineCode,
                                             MaterialQuantity requestedQuantity, DispatchStatus dispatchStatus, LocalDateTime requestedAt) {
        return new DispatchOrder(id, siloId, productionLineCode, requestedQuantity, dispatchStatus, requestedAt);
    }

    /** Registers the event once the repository has assigned the permanent identifier. */
    public void onCreated() {
        if (id == null || id <= 0) throw new IllegalStateException("Order ID required");
        registerDomainEvent(new DispatchOrderCreatedEvent(siloId, id, requestedQuantity, requestedAt));
    }
}