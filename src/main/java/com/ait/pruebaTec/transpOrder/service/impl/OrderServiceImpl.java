package com.ait.pruebaTec.transpOrder.service.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ait.pruebaTec.transpOrder.entity.Driver;
import com.ait.pruebaTec.transpOrder.entity.Orden;
import com.ait.pruebaTec.transpOrder.repository.OrderRepository;
import com.ait.pruebaTec.transpOrder.service.OrderService;
import com.ait.pruebaTec.transpOrder.utilidades.ValidaStatus;

@Service
public class OrderServiceImpl implements OrderService{
	
	@Autowired
	private OrderRepository orderRepository;

	@Override
	public Orden createNewOrder(String origin, String destination, LocalDate createdAt) {
		Orden orden= new Orden();
		orden.setOrigin(origin);
		orden.setDestination(destination);
		orden.setCreatedAt(createdAt);
		orden.setStatus("CREATED");
		
		return orderRepository.save(orden);
	}

	@Override
	public ResponseEntity<?> changeSatus(int idOrder, String status, int idDriver) {
		Orden orden= new Orden();
		orden= orderRepository.findById(idOrder).
				orElseThrow(() -> new RuntimeException("No se encontro la orden"));
		
		ValidaStatus valida= new ValidaStatus();
		String val= valida.validaStat(orden.getStatus(), status);
		
		if (val.equals("Actualizado1")) {
			
			Driver d= new Driver();
			
			d.setIdDriver(idDriver);
			orden.setIdDriver(d);
			orden.setStatus(status);
			orden.setUpdatedAt(LocalDate.now());
			
			return ResponseEntity.ok(orderRepository.save(orden));
			
		} else if (val.equals("Actualizado")) {
			
			orden.setStatus(status);
			return ResponseEntity.ok(orderRepository.save(orden));
			
		} else {
			
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(val);
			
		} 
	}

	@Override
	public Orden getOrderById(int idOrder) {
		Orden orden= new Orden();
		
		orden= orderRepository.findById(idOrder).
				orElseThrow(() -> new RuntimeException("No se encontro la orden"));
		
		return orden;
	}

	@Override
	public List<Orden> getOrderByStatus(String Status) {
		List<Orden> orden= new ArrayList<Orden>();
		
		orden= orderRepository.findByStatus(Status);
		
		return orden;
	}

	@Override
	public List<Orden> getOrderByCreatedAt(LocalDate createdAt) {
		List<Orden> orden= new ArrayList<Orden>();
		
		orden= orderRepository.findByCreatedAt(createdAt);
		
		return orden;
	}

	@Override
	public List<Orden> getOrderByOrigin(String origin) {
		List<Orden> orden= new ArrayList<Orden>();
		
		orden= orderRepository.findByOrigin(origin);
		
		return orden;
	}

	@Override
	public List<Orden> getOrderByDestination(String destination) {
		List<Orden> orden= new ArrayList<Orden>();
		
		orden= orderRepository.findByDestination(destination);
		
		return orden;
	}

}
