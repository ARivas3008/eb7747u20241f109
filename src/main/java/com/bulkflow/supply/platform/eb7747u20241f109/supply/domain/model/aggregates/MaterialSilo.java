package com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.valueobjects.SiloStatus;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.exceptions.DispatchRuleViolationException;
import lombok.Getter;

import static com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.exceptions.DispatchRuleViolationException.Reason.*;

@Getter
public class MaterialSilo extends AbstractDomainAggregateRoot<MaterialSilo> {
    private final Long id;
    private final String siloCode;
    private final String locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderId;
    private final Long version;

    public MaterialSilo(String siloCode, String locationCode, MaterialQuantity availableQuantity) {
        this(null, siloCode, locationCode, availableQuantity, null, null);
    }

    private MaterialSilo(Long id, String siloCode, String locationCode, MaterialQuantity availableQuantity,
                         Long activeOrderId, Long version) {
        if (siloCode == null || !siloCode.matches("BF-[0-9]{6}") ||
                locationCode == null || locationCode.isBlank() || availableQuantity == null)
            throw new IllegalArgumentException("silo.invalid");
        this.id = id;
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
        this.activeOrderId = activeOrderId;
        this.version = version;
    }

    public static MaterialSilo reconstitute(Long id, String siloCode, String locationCode,
                                            MaterialQuantity availableQuantity, Long activeOrderId, Long version) {
        return new MaterialSilo(id, siloCode, locationCode, availableQuantity, activeOrderId, version);
    }

    public SiloStatus getSiloStatus() {
        return availableQuantity.amount().signum() > 0 && activeOrderId == null
                ? SiloStatus.AVAILABLE : SiloStatus.UNAVAILABLE;
    }

    public boolean isEligibleForDispatch() {
        return getSiloStatus() == SiloStatus.AVAILABLE;
    }

    public void validateDispatch(MaterialQuantity requestedQuantity) {
        if (!isEligibleForDispatch()) throw new DispatchRuleViolationException(UNAVAILABLE);
        if (availableQuantity.unit() != requestedQuantity.unit())
            throw new DispatchRuleViolationException(UNIT_MISMATCH);
        if (availableQuantity.amount().compareTo(requestedQuantity.amount()) < 0)
            throw new DispatchRuleViolationException(INSUFFICIENT);
    }

    public void registerOrder(Long orderId, MaterialQuantity requestedQuantity) {
        if (orderId == null || orderId <= 0 || requestedQuantity == null ||
                requestedQuantity.amount().signum() <= 0)
            throw new IllegalArgumentException("order.invalid");
        if (orderId.equals(activeOrderId)) return;
        validateDispatch(requestedQuantity);
        availableQuantity = availableQuantity.subtract(requestedQuantity);
        activeOrderId = orderId;
    }
}