package com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.DispatchOrder;


public interface DispatchOrderRepository {
    DispatchOrder save(DispatchOrder order);
}