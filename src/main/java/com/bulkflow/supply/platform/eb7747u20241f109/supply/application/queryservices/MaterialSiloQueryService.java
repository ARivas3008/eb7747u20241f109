package com.bulkflow.supply.platform.eb7747u20241f109.supply.application.queryservices;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.application.queries.GetAllMaterialSilosQuery;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.MaterialSilo;
import java.util.List;

public interface MaterialSiloQueryService {
    List<MaterialSilo> handle(GetAllMaterialSilosQuery query);
}