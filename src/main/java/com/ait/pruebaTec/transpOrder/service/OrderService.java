package com.ait.pruebaTec.transpOrder.service;

import java.time.*;
import java.util.List;

import org.springframework.http.ResponseEntity;

import com.ait.pruebaTec.transpOrder.entity.Orden;

public interface OrderService {

	public Orden createNewOrder(String origin, String destination, LocalDate createdAt);
	public ResponseEntity<?> changeSatus(int idOrder, String status, int idDriver);
	public Orden getOrderById(int idOrder);
	public List<Orden> getOrderByStatus(String Status);
	public List<Orden> getOrderByCreatedAt(LocalDate createdAt);
	public List<Orden> getOrderByOrigin(String origin);
	public List<Orden> getOrderByDestination(String destination);
}
