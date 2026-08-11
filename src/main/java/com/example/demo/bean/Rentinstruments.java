package com.example.demo.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Rentinstruments {


	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	private int Rent_Id;
	public int getRent_Id() {
		return Rent_Id;
	}
	public void setRent_Id(int rent_Id) {
		Rent_Id = rent_Id;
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
	private String product_name;
	private String product_image;
	private String product_price;
}
