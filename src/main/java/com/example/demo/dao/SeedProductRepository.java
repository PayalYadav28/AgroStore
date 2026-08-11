package com.example.demo.dao;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.bean.SeedProducts;

public interface SeedProductRepository extends CrudRepository<SeedProducts,Integer> {

}
