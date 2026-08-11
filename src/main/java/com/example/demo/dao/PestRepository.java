package com.example.demo.dao;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.bean.Pesticides;

public interface PestRepository  extends CrudRepository<Pesticides,Integer>{

}
