package com.company.vehicles.service.Impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.company.vehicles.dto.OperationResponseDto;
import com.company.vehicles.dto.VehicleResponseDto;
import com.company.vehicles.dto.VehicleStockRequestDto;
import com.company.vehicles.entity.Vehicle;
import com.company.vehicles.mapper.VehicleMapper;
import com.company.vehicles.repository.VehicleRepository;
import com.company.vehicles.service.VehicleService;

@Service
public class VehicleServiceImpl implements VehicleService {


    private final VehicleRepository repository;
    private final VehicleMapper mapper;

	public VehicleServiceImpl(VehicleRepository repository, VehicleMapper mapper) {
		this.repository = repository;
		this.mapper = mapper;
	}

	@Override
	public List<VehicleResponseDto> getAllActiveVehicles() {

        return repository.findByDeleted("N").stream().map(mapper::toDto).collect(Collectors.toList());
	}

	@Override
	public List<VehicleResponseDto> getLowStockExpensive() {

        return repository.findByDeletedAndPriceGreaterThanAndStockLessThan("N", 20000.0, 10).stream().map(mapper::toDto).collect(Collectors.toList());

	}

	@Override
	@Transactional
	public OperationResponseDto deleteByModel(String model) {

		//Si es que no se encuentra el vehiculo por su modelo lanza el Not found
		Vehicle vehicle= repository.findByModel(model).orElseThrow(() -> new RuntimeException("404"));

        //Ver si se encuentra eliminado o no para ver si seguir
		if("S".equals(vehicle.getDeleted())){
			throw new RuntimeException("409");
		}


		//Verdadera eliminacion
		vehicle.setDeleted("S");
		repository.save(vehicle);

		return new OperationResponseDto("Se ha eliminado exitosamente");
	}

	@Override
	@Transactional
	public VehicleResponseDto updateStock(VehicleStockRequestDto request) {

		//Validar que el stock no sea menor a 0
		if(request.getStock()<0){
           throw new RuntimeException("400");
		}


		//Buscar por id
		Vehicle vehicle= repository.findById(request.getId()).orElseThrow(()-> new RuntimeException("404"));


		//Si no falló entonces actualizar Stock
		vehicle.setStock(request.getStock());
		


		//Ultimos pasos

		Vehicle saved= repository.save(vehicle);

		return mapper.toDto(saved);


	}
    
}
