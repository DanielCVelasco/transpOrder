package com.ait.pruebaTec.transpOrder.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity

public class Driver {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int idDriver;
	
	private String name;
	private String licenceNumber;
	private boolean active;
	
	@OneToMany(mappedBy = "idDriver", cascade = CascadeType.ALL)
	private List<Orden> idOrder;
	
	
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

	public List<Orden> getIdOrder() {
		return idOrder;
	}

	public void setIdOrder(List<Orden> idOrder) {
		this.idOrder = idOrder;
	}
}
