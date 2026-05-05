package com.ait.pruebaTec.transpOrder.utilidades;


public class ValidaStatus {
	
	public String validaStat(String status1, String status2) {
		String v= "";
		
		
		if (status1.equals("CREATED")) {
			
			if (status2.equals("IN_TRANSIT")) {
				
				v= "Actualizado1";
				
			} else if (status2.equals("CANCELLED")) {
				
				v= "Actualizado";
				
			} else {
				
				v= "El Estatus no puede pasar de CREATED a " + status2;
				
			}
			
		} else if (status1.equals("IN_TRANSIT")) {
			
			if (status2.equals("DELIVERED")) {
				
				v= "Actualizado";
				
			} else if (status2.equals("CANCELLED")) {
				
				v= "Actualizado";
				
			} else {
				
				v= "El Estatus no puede pasar de IN_TRANSIT a " + status2;
			}
			
		} else if (status1.equals("DELIVERED")) {
			
			v= "El Estatus ya es DELIVERED, no puedes cambiarlo.";
			
		} else if (status1.equals("CANCELLED")) {
			
			v= "El Estatus ya es CANCELLED, no puedes cambiarlo.";
			
		} else {
			
			v= "El Estatus " + status1 + " no es valido.";
		}
		
		return v;
	}

}
