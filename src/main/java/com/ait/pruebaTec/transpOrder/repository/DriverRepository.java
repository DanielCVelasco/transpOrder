package com.ait.pruebaTec.transpOrder.repository;


import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ait.pruebaTec.transpOrder.entity.Driver;

@Repository
public interface DriverRepository extends CrudRepository<Driver, Integer>{
	
	List<Driver> findByActive(boolean active);

}
