package com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.SupplyOrder;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.repositories.SupplyOrderRepository;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.assemblers.SupplyOrderPersistenceAssembler;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.repositories.SupplyOrderPersistenceRepository;
import org.springframework.stereotype.Repository;

@Repository
public class SupplyOrderRepositoryImpl implements SupplyOrderRepository {

    private final SupplyOrderPersistenceRepository supplyOrderPersistenceRepository;

    public SupplyOrderRepositoryImpl(SupplyOrderPersistenceRepository supplyOrderPersistenceRepository) {
        this.supplyOrderPersistenceRepository = supplyOrderPersistenceRepository;
    }

    @Override
    public SupplyOrder save(SupplyOrder supplyOrder) {
        var entity = SupplyOrderPersistenceAssembler.toPersistenceFromDomain(supplyOrder);
        var savedEntity = supplyOrderPersistenceRepository.save(entity);
        return SupplyOrderPersistenceAssembler.toDomainFromPersistence(savedEntity);
    }
}