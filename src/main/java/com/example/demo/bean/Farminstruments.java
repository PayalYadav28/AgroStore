package com.example.demo.bean;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Farminstruments {

	

		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Id
		private int Instru_Id;
		private String product_name;
		private String product_image;
		private String product_price;
		public int getInstru_Id() {
			return Instru_Id;
		}
		public void setInstru_Id(int instru_Id) {
			Instru_Id = instru_Id;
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


