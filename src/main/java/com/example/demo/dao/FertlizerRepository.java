package com.example.demo.dao;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.bean.Fertilizers;

public interface FertlizerRepository extends CrudRepository<Fertilizers,Integer> {

}
