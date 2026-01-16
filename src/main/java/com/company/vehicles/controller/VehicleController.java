package com.company.vehicles.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.vehicles.dto.OperationResponseDto;
import com.company.vehicles.dto.VehicleResponseDto;
import com.company.vehicles.dto.VehicleStockRequestDto;
import com.company.vehicles.service.VehicleService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

	public VehicleController(VehicleService service) {
		this.service = service;
	}

    @GetMapping
    public ResponseEntity<List<VehicleResponseDto>> getAll(){
        return ResponseEntity.ok(service.getAllActiveVehicles());
    }

    @GetMapping("/low-stock-expensive")
    public ResponseEntity<List<VehicleResponseDto>> getByCondition(){
        return ResponseEntity.ok(service.getLowStockExpensive());
    }

    @GetMapping("/delete/{model}")
    public ResponseEntity<OperationResponseDto> deleteByModel(@PathVariable String model){
        return ResponseEntity.ok(service.deleteByModel(model));
    }

    @GetMapping("/stock")
    public ResponseEntity<VehicleResponseDto> updateByModel(@RequestBody VehicleStockRequestDto request){
        return ResponseEntity.ok(service.updateStock(request));
    }

    
}
