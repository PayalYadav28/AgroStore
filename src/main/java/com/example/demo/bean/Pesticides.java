package com.example.demo.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pesticides {

	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int Pest_ID;
	private String product_name;
	private String product_image;
	private String product_price;
	public int getPest_ID() {
		return Pest_ID;
	}
	public void setPest_ID(int pest_ID) {
		Pest_ID = pest_ID;
	}
	public String getProduct_name() {
		return product_name;
	}
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}
	public String getProduct_image() {
		return product_image;
	}
	public void setProduct_image(String product_image) {
		this.product_image = product_image;
	}
	public String getProduct_price() {
		return product_price;
	}
	public void setProduct_price(String product_price) {
		this.product_price = product_price;
	}
	
	
	
}
