package com.ait.pruebaTec.transpOrder.service;

import java.util.List;

import com.ait.pruebaTec.transpOrder.DTO.DriverDTO;
import com.ait.pruebaTec.transpOrder.entity.Driver;

public interface DriverService {

	public Driver createNew(DriverDTO driver);
	public List<DriverDTO> getByStatus(boolean Status);
}
 