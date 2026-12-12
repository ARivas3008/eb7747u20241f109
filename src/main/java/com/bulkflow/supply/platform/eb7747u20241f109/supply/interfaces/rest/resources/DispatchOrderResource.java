package com.bulkflow.supply.platform.eb7747u20241f109.supply.interfaces.rest.resources;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.interfaces.rest.resources.MaterialQuantityResource;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.valueobjects.DispatchStatus;

public record DispatchOrderResource(Long id, Long siloId, String productionLineCode,
                                    MaterialQuantityResource requestedQuantity, String requestedAt, DispatchStatus dispatchStatus) {}