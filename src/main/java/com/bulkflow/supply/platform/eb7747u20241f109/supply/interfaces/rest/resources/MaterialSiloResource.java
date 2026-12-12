package com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.resources;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.resources.MaterialQuantityResource;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.valueobjects.SiloStatus;

public record MaterialSiloResource(Long id, String siloCode, String locationCode,
                                   MaterialQuantityResource availableQuantity, Long activeOrderId, SiloStatus siloStatus) {}