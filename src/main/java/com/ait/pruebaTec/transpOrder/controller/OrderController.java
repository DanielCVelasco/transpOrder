package com.ait.pruebaTec.transpOrder.controller;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.config.JpaRepositoryNameSpaceHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ait.pruebaTec.transpOrder.entity.Orden;
import com.ait.pruebaTec.transpOrder.service.OrderService;

@Controller
@RequestMapping("/ordenes")
public class OrderController {

	@Autowired
	private OrderService orderService;
	
	@PostMapping("/crearOrden")
	public ResponseEntity<?> crearOrden(@RequestParam String origin, String destination){
		Orden orden= new Orden();
		orden= orderService.createNewOrder(origin, destination, LocalDate.now());
		
		if(orden == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al crear Conductor");
		} else {
			return ResponseEntity.ok(orden);
		}
	}
	
	@PostMapping("/cambiarStatus")
	public ResponseEntity<?> cambiarStatus(@RequestParam int idOrder, String status, int idDriver) {
		ResponseEntity<?> response;
		
		try {
			response= orderService.changeSatus(idOrder, status, idDriver); 
			return response;
		}catch(Exception e) {
			response= ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e);
		}
		return response;
	}
	
	@GetMapping("obtenerOrden/{idOrder}")
	public ResponseEntity<?> getOrderId(@PathVariable int idOrder){
		Orden orden= new Orden();
		
		orden= orderService.getOrderById(idOrder);
		
		if(orden == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al crear Conductor");
		} else {
			return ResponseEntity.ok(orden);
		}
	}
	
	@GetMapping("/filtraOrden")
	public ResponseEntity<?> getfilterOrden(@RequestParam String status, String origin, String destination, String created){
		System.out.println("status: " + status + " origen: " + origin + " destino: " + destination + " creado: " + created);
		
		List<Orden> orden= new ArrayList<Orden>();
		
		if (status != null && !status.isEmpty() ) {
			System.out.println("entra a status");
			orden= orderService.getOrderByStatus(status);
		} 
		else if (origin != null && !origin.isEmpty()) {
			orden= orderService.getOrderByOrigin(origin);
		}

		else if (destination != null && !destination.isEmpty()) {
			System.out.println("entra a destination");
			orden= orderService.getOrderByDestination(destination);
		}

		else if (created != null && !created.isEmpty()) {
			String[] fecha= created.split("/"); 
			System.out.println("año: " + fecha[2] + " mes: " + fecha[1] + " dia: " + fecha[0]);
			int year= Integer.parseInt(fecha[0]);
			int month= Integer.parseInt(fecha[1]);
		    int day= Integer.parseInt(fecha[2]);
		    
			LocalDate ld= LocalDate.of(year, month, day);
			orden= orderService.getOrderByCreatedAt(ld);
		}
		
		if (orden.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al otener los datos");
		} else {
			return ResponseEntity.ok(orden);
		}
	}
}
