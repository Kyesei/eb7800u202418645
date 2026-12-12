package com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.adapters;

import com.agroflow.irrigation.platform.u202418645.irrigation.domain.model.aggregates.WaterStation;
import com.agroflow.irrigation.platform.u202418645.irrigation.domain.repositories.WaterStationRepository;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.assemblers.WaterStationPersistenceAssembler;
import com.agroflow.irrigation.platform.u202418645.irrigation.infrastructure.persistence.jpa.repositories.WaterStationPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class WaterStationRepositoryImpl implements WaterStationRepository {

    private final WaterStationPersistenceRepository waterStationPersistenceRepository;

    public WaterStationRepositoryImpl(WaterStationPersistenceRepository waterStationPersistenceRepository) {
        this.waterStationPersistenceRepository = waterStationPersistenceRepository;
    }

    @Override
    public Optional<WaterStation> findById(Long id) {
        return waterStationPersistenceRepository.findById(id)
                .map(WaterStationPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<WaterStation> findAll() {
        return waterStationPersistenceRepository.findAll().stream()
                .map(WaterStationPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public long count() {
        return waterStationPersistenceRepository.count();
    }

    @Override
    public WaterStation save(WaterStation waterStation) {
        var entityToSave = WaterStationPersistenceAssembler.toPersistenceFromDomain(waterStation);
        var savedEntity = waterStationPersistenceRepository.save(entityToSave);
        return WaterStationPersistenceAssembler.toDomainFromPersistence(savedEntity);
    }
}