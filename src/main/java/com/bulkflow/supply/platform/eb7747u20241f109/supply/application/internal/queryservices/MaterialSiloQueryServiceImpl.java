package com.bulkflow.supply.platform.eb7747u20241f109.supply.application.internal.queryservices;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.queryservices.MaterialSiloQueryService;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories.MaterialSiloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialSiloQueryServiceImpl implements MaterialSiloQueryService {
    private final MaterialSiloRepository repository;
    @Override
    @Transactional(readOnly = true)
    public List<MaterialSilo> handle(GetAllMaterialSilosQuery query) {
        return repository.findAll();
    }
}