package com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.exceptions;

import lombok.Getter;

@Getter
public class DispatchRuleViolationException extends RuntimeException {
    public enum Reason { NOT_FOUND, UNAVAILABLE, UNIT_MISMATCH, INSUFFICIENT }
    private final Reason reason;

    public DispatchRuleViolationException(Reason reason) {
        super(reason.name());
        this.reason = reason;
    }
}