package com.bulkflow.supply.platform.shared.interfaces.rest.resources;

import java.math.BigDecimal;

public record MaterialQuantityResource(BigDecimal amount, String unit) {}