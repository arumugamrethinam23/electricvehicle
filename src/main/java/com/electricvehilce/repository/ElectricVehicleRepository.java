package com.electricvehilce.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.electricvehilce.model.ElectricVehicle;

public interface ElectricVehicleRepository extends JpaRepository<ElectricVehicle, String>{
	
	
	  Page<ElectricVehicle> findByCountyContainingIgnoreCaseOrCityContainingIgnoreCaseOrStateContainingIgnoreCase(
		        String county, String city, String state, Pageable pageable
		    );

}
