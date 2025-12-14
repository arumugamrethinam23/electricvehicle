package com.electricvehilce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "electric_vehiclemini")
public class ElectricVehicle {
	
	@Id
    private String vin;

    private String county;
    private String city;
    private String state;
    private String postalCode;
    private Integer modelYear;
    private String make;
    private String model;
    private String electricVehicleType;
    private String cafvEligibility;
    private Integer electricRange;
    private Integer baseMsrp;
    private Integer legislativeDistrict;
    private Long dolVehicleId;
    private String vehicleLocation;
    private String electricUtility;
    private String censesTract;


}
