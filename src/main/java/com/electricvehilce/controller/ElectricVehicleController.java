package com.electricvehilce.controller;


import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.electricvehilce.model.ElectricVehicle;
import com.electricvehilce.service.ElectricVehicleService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(name = "Electric Vehicle APIs", description = "CRUD & Search APIs")
@RestController
@RequestMapping("/api/evs")
public class ElectricVehicleController {
	
	private final ElectricVehicleService service;

    public ElectricVehicleController(ElectricVehicleService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ElectricVehicle create(@RequestBody ElectricVehicle ev) {
        return service.save(ev);
    }

    // GET by VIN
    @Operation(summary = "GET by VIN")
    @GetMapping("/{vin}")
    public ElectricVehicle getByVin(@PathVariable String vin) {
        return service.getByVin(vin);
    }

    // GET ALL (Pagination)
    @GetMapping
    public Page<ElectricVehicle> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getAll(page, size);
    }

    // SEARCH (County / City / State)
    @GetMapping("/search")
    public Page<ElectricVehicle> search(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.searchByLocation(keyword, page, size);
    }

    // UPDATE
    @PutMapping("/{vin}")
    public ElectricVehicle update(
            @PathVariable String vin,
            @RequestBody ElectricVehicle ev) {
        return service.update(vin, ev);
    }

    // DELETE
    @DeleteMapping("/{vin}")
    public void delete(@PathVariable String vin) {
        service.delete(vin);
    }

}
