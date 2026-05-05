package com.ait.pruebaTec.transpOrder.DTO;

import com.ait.pruebaTec.transpOrder.entity.Driver;

public class DriverDTO {

	private int idDriver;
	private String name;
	private String licenceNumber;
	private boolean active;
	
	private OrderDTO idOrden;
	
	
	
	public DriverDTO() {
		
	}

	public int getIdDriver() {
		return idDriver;
	}
	
	public void setIdDriver(int idDriver) {
		this.idDriver = idDriver;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getLicenceNumber() {
		return licenceNumber;
	}
	
	public void setLicenceNumber(String licenceNumber) {
		this.licenceNumber = licenceNumber;
	}
	
	public boolean getActive() {
		return active;
	}
	
	public void setActive(boolean active) {
		this.active = active;
	}

	public OrderDTO getIdOrden() {
		return idOrden;
	}

	public void setIdOrden(OrderDTO idOrden) {
		this.idOrden = idOrden;
	}

	public DriverDTO(Driver driver) {
		this.idDriver = driver.getIdDriver();
		this.name = driver.getName();
		this.licenceNumber = driver.getLicenceNumber();
		this.active = driver.getActive();
		//this.idOrden = (OrderDTO) driver.getIdOrder();
	}
	
	
}
