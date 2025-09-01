package com.example.demo.com.example.model;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenuOrder implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private String orderIdentifier;
	
	private int orderId;
	
	private List<String> orderList; 
	
	private String customerName;
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "MenuOrder{" + "oderIdentifer= " + orderIdentifier + '\'' + 
				", orderId= " + orderId +
				", orderList= " + orderList +
				", customerName= " + customerName + '\'' + '}';
	}

}
