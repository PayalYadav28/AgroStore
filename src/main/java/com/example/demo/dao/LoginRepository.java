package com.example.demo.dao;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.bean.Login;

public interface LoginRepository extends CrudRepository<Login, String> {

}
