package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Staff;

public interface staffrepo extends JpaRepository<Staff, String> {

}
