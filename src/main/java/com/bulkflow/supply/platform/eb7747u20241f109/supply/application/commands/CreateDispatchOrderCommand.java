package com.bulkflow.supply.platform.eb7747u20241f109.supply.application.commands;

import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialQuantity;
import java.time.LocalDateTime;

public record CreateDispatchOrderCommand(Long siloId, String productionLineCode,
                                         MaterialQuantity requestedQuantity, LocalDateTime requestedAt) {}