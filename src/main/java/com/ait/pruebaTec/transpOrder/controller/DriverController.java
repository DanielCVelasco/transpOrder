package com.ait.pruebaTec.transpOrder.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ait.pruebaTec.transpOrder.DTO.DriverDTO;
import com.ait.pruebaTec.transpOrder.entity.Driver;
import com.ait.pruebaTec.transpOrder.service.DriverService;

@Controller
@RequestMapping("/drivers")
public class DriverController {

	@Autowired
	private DriverService driverService;
	
	@PostMapping("/createDriver")
	public ResponseEntity<?> createDriver(@RequestBody DriverDTO driver) {
		Driver d= new Driver();
		
		d= driverService.createNew(driver);
		
		if(d == null && d.toString().isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al crear Conductor");
		} else {
			return ResponseEntity.ok(d);
		}
	}
	
	@GetMapping("/getStatusDrivers")
	public ResponseEntity<?> getDriversStatus(@RequestParam boolean status) throws Exception{
		System.out.println("estatus controller " + status);
		List<DriverDTO> driver= driverService.getByStatus(status);
		
		
		if (driver.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontraron Conductores");
		} else {
			return ResponseEntity.ok(driver);
		}
	}
}
