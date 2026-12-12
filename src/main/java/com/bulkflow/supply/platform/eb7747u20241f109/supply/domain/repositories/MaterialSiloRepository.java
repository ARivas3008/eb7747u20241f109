package com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.MaterialSilo;
import java.util.List;
import java.util.Optional;

public interface MaterialSiloRepository {
    Optional<MaterialSilo> findById(Long id);
    List<MaterialSilo> findAll();
    long count();
    MaterialSilo save(MaterialSilo silo);
}