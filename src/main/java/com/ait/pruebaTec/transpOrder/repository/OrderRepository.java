package com.ait.pruebaTec.transpOrder.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ait.pruebaTec.transpOrder.entity.Driver;
import com.ait.pruebaTec.transpOrder.entity.Orden;

import java.time.LocalDate;


@Repository
public interface OrderRepository extends CrudRepository<Orden, Integer>{

	List<Orden> findByIdDriver(Driver idDriver);
	List<Orden> findByStatus(String status);
	List<Orden> findByCreatedAt(LocalDate createdAt);
	List<Orden> findByDestination(String destination);
	List<Orden> findByOrigin(String origin);
}
