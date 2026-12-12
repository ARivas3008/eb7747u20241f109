package com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.events;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialQuantity;
import java.time.LocalDateTime;

public record DispatchOrderCreatedEvent(Long siloId, Long orderId,
                                        MaterialQuantity requestedQuantity, LocalDateTime requestedAt) {}