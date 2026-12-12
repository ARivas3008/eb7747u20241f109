package com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.adapters;

import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.model.aggregates.MaterialSilo;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.domain.repositories.MaterialSiloRepository;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.assemblers.MaterialSiloPersistenceAssembler;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.entities.MaterialSiloPersistenceEntity;
import com.bulkflow.supply.platform.eb7747u20241f109.supply.infrastructure.persistence.jpa.repositories.MaterialSiloPersistenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MaterialSiloRepositoryImpl implements MaterialSiloRepository {
    private final MaterialSiloPersistenceRepository repository;

    @Override
    public Optional<MaterialSilo> findById(Long id) {
        return repository.findById(id).map(MaterialSiloPersistenceAssembler::toDomainFromPersistence);
    }
    @Override
    public List<MaterialSilo> findAll() {
        return repository.findAll().stream().map(MaterialSiloPersistenceAssembler::toDomainFromPersistence).toList();
    }
    @Override
    public long count() { return repository.count(); }

    @Override
    public MaterialSilo save(MaterialSilo silo) {
        MaterialSiloPersistenceEntity entity;
        if (silo.getId() == null) {
            entity = MaterialSiloPersistenceAssembler.toPersistenceFromDomain(silo);
        } else {
            entity = repository.findById(silo.getId()).orElseThrow(() ->
                    new ObjectOptimisticLockingFailureException(MaterialSiloPersistenceEntity.class, silo.getId()));
            if (!Objects.equals(silo.getVersion(), entity.getVersion()))
                throw new ObjectOptimisticLockingFailureException(MaterialSiloPersistenceEntity.class, silo.getId());
            MaterialSiloPersistenceAssembler.applyOrderState(silo, entity);
        }
        return MaterialSiloPersistenceAssembler.toDomainFromPersistence(repository.saveAndFlush(entity));
    }
}