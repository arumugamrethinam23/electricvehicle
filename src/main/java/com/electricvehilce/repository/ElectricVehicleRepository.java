package com.electricvehilce.repository;

public interface ElectricVehicleRepository extends JpaRepository<ElectricVehicle, String>{
	
	
	  Page<ElectricVehicle> findByCountyContainingIgnoreCaseOrCityContainingIgnoreCaseOrStateContainingIgnoreCase(
		        String county, String city, String state, Pageable pageable
		    );

}
