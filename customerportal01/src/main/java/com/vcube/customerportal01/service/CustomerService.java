package com.vcube.customerportal01.service;

import java.util.List;

import com.vcube.customerportal01.model.Customer;

public interface CustomerService {

	
	
	public abstract List<Customer>getAllCustomers();
	
	Customer saveCustomer(Customer customer);
	
	Customer getCustomerById(Integer id);
	
	Customer updateCustomer(Customer customer);
	
	void deleteCustomer(Integer id);

	
}
