package com.example.demo.dao;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.bean.Product;

public interface ProductRepository extends CrudRepository<Product,Integer>{

}
