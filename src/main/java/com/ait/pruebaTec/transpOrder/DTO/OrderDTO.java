package com.ait.pruebaTec.transpOrder.DTO;

import java.util.Date;

public class OrderDTO {

	private int idOrder;
	private String status;
	private String origin;
	private String destination;
	private Date createdAt; 
	private Date updatedAt;
	
	private DriverDTO idDriver;
	
	public int getIdOrder() {
		return idOrder;
	}
	public void setIdOrder(int idOrder) {
		this.idOrder = idOrder;
	}
	
	public String getStatus() {
		return status;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getOrigin() {
		return origin;
	}
	
	public void setOrigin(String origin) {
		this.origin = origin;
	}
	
	public String getDestination() {
		return destination;
	}
	
	public void setDestination(String destination) {
		this.destination = destination;
	}
	
	public Date getCreatedAt() {
		return createdAt;
	}
	
	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
	
	public Date getUpdatedAt() {
		return updatedAt;
	}
	
	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	public DriverDTO getIdDriver() {
		return idDriver;
	}
	
	public void setIdDriver(DriverDTO idDriver) {
		this.idDriver = idDriver;
	}
}
