package com.bulkflow.supply.platform.eb7747u20241f109.supply.application.internal.eventhandlers;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories.MaterialSiloRepository;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialQuantity;
import com.bulkflow.supply.platform.eb7747u20241f109.shared.domain.model.valueobjects.MaterialUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {
    private final MaterialSiloRepository repository;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void onApplicationReady() {
        if (repository.count() != 0) return;
        repository.save(new MaterialSilo("BF-530001", "PLT01", new MaterialQuantity(new BigDecimal("18000"), MaterialUnit.KG)));
        repository.save(new MaterialSilo("BF-530002", "PLT02", new MaterialQuantity(new BigDecimal("62.5"), MaterialUnit.TON)));
        repository.save(new MaterialSilo("BF-530003", "PLT03", new MaterialQuantity(BigDecimal.ZERO, MaterialUnit.KG)));
        repository.save(new MaterialSilo("BF-530004", "PLT04", new MaterialQuantity(new BigDecimal("8750.25"), MaterialUnit.KG)));
    }
}