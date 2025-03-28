package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.customer;

public interface custrepo extends JpaRepository<customer, String> {

}
