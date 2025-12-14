package com.electricvehilce.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.electricvehilce.model.ElectricVehicle;
import com.electricvehilce.repository.ElectricVehicleRepository;
@Service
public class ElectricVehicleService {
	
	private final ElectricVehicleRepository repository;

    public ElectricVehicleService(ElectricVehicleRepository repository) {
        this.repository = repository;
    }

    public ElectricVehicle save(ElectricVehicle ev) {
        return repository.save(ev);
    }

    public ElectricVehicle getByVin(String vin) {
        return repository.findById(vin)
                .orElseThrow(() -> new RuntimeException("VIN not found"));
    }

    public Page<ElectricVehicle> getAll(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    public Page<ElectricVehicle> searchByLocation(
            String keyword, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        return repository
            .findByCountyContainingIgnoreCaseOrCityContainingIgnoreCaseOrStateContainingIgnoreCase(
                keyword, keyword, keyword, pageable
            );
    }

    public ElectricVehicle update(String vin, ElectricVehicle ev) {
        ElectricVehicle existing = getByVin(vin);
        ev.setVin(existing.getVin());
        return repository.save(ev);
    }

    public void delete(String vin) {
        repository.deleteById(vin);
    }

}
