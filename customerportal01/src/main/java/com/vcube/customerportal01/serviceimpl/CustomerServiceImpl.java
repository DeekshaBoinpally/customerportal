package com.vcube.customerportal01.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.customerportal01.model.Customer;
import com.vcube.customerportal01.repo.CustomerRepo;
import com.vcube.customerportal01.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	CustomerRepo customerRepo;

	@Override
	public List<Customer> getAllCustomers() {
		return customerRepo.findAll();
	}

	@Override
	public Customer saveCustomer(Customer customer) {
		return customerRepo.save(customer);
	}

	@Override
	public Customer getCustomerById(Integer id) {
		return customerRepo.findById(id).orElseThrow();
	}

	@Override
	public Customer updateCustomer(Customer customer) {
		return customerRepo.save(customer);
	}

//	@Override
//	public Customer updateCustomer(Customer customer) {
//
//		Customer dbCustomer = customerRepo.findById(id).orElseThrow(
//				() -> new RuntimeException("Customer Not Found"));
//
//		dbCustomer.setCustomerName(customer.getCustomerName());
//		dbCustomer.setCustomerEmail(customer.getCustomerEmail());
//		dbCustomer.setCustomerCity(customer.getCustomerCity());
//		dbCustomer.setCustomerPhone(customer.getCustomerPhone());
//		customerRepo.save(dbCustomer);
//		return dbCustomer;
//	}

	@Override
	public void deleteCustomer(Integer id) {
		customerRepo.deleteById(id);
	}

}