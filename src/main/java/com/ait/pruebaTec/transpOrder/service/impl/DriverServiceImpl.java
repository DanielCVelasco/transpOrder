package com.ait.pruebaTec.transpOrder.service.impl;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ait.pruebaTec.transpOrder.DTO.DriverDTO;
import com.ait.pruebaTec.transpOrder.entity.Driver;
import com.ait.pruebaTec.transpOrder.repository.DriverRepository;
import com.ait.pruebaTec.transpOrder.service.DriverService;

@Service
public class DriverServiceImpl implements DriverService{

	@Autowired
	private DriverRepository driverRepository;
	
	@Override
	public Driver createNew(DriverDTO driver) {
		Driver d= new Driver();
		
		d.setIdDriver(driver.getIdDriver());
		//d.setIdOrder(driver.get)
		d.setLicenceNumber(driver.getLicenceNumber());
		d.setName(driver.getName());
		d.setActive(driver.getActive());
		
		return driverRepository.save(d);
	}

	@Override
	public List<DriverDTO> getByStatus(boolean Status) {
		System.out.println("el status serviceimpl " + Status);
		List<Driver> drivers= driverRepository.findByActive(Status);
		System.out.println("drivers " + drivers.get(0).getName());
		
		List<DriverDTO> drive= drivers.stream().map(DriverDTO::new).
				collect(Collectors.toList());
		
		System.out.println("drivers " + drive.get(0).getName());
		
		return drive;
	}

}
