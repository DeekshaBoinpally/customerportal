package com.vcube.customerportal01.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.customerportal01.model.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer> {

}