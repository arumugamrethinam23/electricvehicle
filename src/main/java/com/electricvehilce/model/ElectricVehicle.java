package com.electricvehilce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "electric_vehicle")
public class ElectricVehicle {
	
	@Id
	private Long dolVehicleId;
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
    
    private String vehicleLocation;
    private String electricUtility;
    private String censesTract;
	public String getVin() {
		return vin;
	}
	public void setVin(String vin) {
		this.vin = vin;
	}
	public String getCounty() {
		return county;
	}
	public void setCounty(String county) {
		this.county = county;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getPostalCode() {
		return postalCode;
	}
	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}
	public Integer getModelYear() {
		return modelYear;
	}
	public void setModelYear(Integer modelYear) {
		this.modelYear = modelYear;
	}
	public String getMake() {
		return make;
	}
	public void setMake(String make) {
		this.make = make;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getElectricVehicleType() {
		return electricVehicleType;
	}
	public void setElectricVehicleType(String electricVehicleType) {
		this.electricVehicleType = electricVehicleType;
	}
	public String getCafvEligibility() {
		return cafvEligibility;
	}
	public void setCafvEligibility(String cafvEligibility) {
		this.cafvEligibility = cafvEligibility;
	}
	public Integer getElectricRange() {
		return electricRange;
	}
	public void setElectricRange(Integer electricRange) {
		this.electricRange = electricRange;
	}
	public Integer getBaseMsrp() {
		return baseMsrp;
	}
	public void setBaseMsrp(Integer baseMsrp) {
		this.baseMsrp = baseMsrp;
	}
	public Integer getLegislativeDistrict() {
		return legislativeDistrict;
	}
	public void setLegislativeDistrict(Integer legislativeDistrict) {
		this.legislativeDistrict = legislativeDistrict;
	}
	public Long getDolVehicleId() {
		return dolVehicleId;
	}
	public void setDolVehicleId(Long dolVehicleId) {
		this.dolVehicleId = dolVehicleId;
	}
	public String getVehicleLocation() {
		return vehicleLocation;
	}
	public void setVehicleLocation(String vehicleLocation) {
		this.vehicleLocation = vehicleLocation;
	}
	public String getElectricUtility() {
		return electricUtility;
	}
	public void setElectricUtility(String electricUtility) {
		this.electricUtility = electricUtility;
	}
	public String getCensesTract() {
		return censesTract;
	}
	public void setCensesTract(String censesTract) {
		this.censesTract = censesTract;
	}
    
    
    


}
