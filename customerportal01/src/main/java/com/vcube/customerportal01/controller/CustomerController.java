package com.vcube.customerportal01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.vcube.customerportal01.model.Customer;
import com.vcube.customerportal01.service.CustomerService;

@Controller
@RequestMapping("/customers")
public class CustomerController {

	@Autowired
	private CustomerService customerService;

	// Home Dashboard
	@GetMapping("/home")
	public String homePage() {
		return "dashboard";
	}

	// Display all customers
	@GetMapping
	public String listCustomers(Model model) {
		model.addAttribute("customers", customerService.getAllCustomers());
		return "list-customers";
	}

	// Open Add Customer Page
	@GetMapping("/add")
	public String addCustomerPage(Model model) {
		model.addAttribute("customer", new Customer());
		return "add-customer";
	}

	// Save Customer
	@PostMapping("/save")
	public String saveCustomer(@ModelAttribute Customer customer) {
		customerService.saveCustomer(customer);
		return "redirect:/customers";
	}

	// Open Edit Page
	@GetMapping("/edit/{id}")
	public String editCustomer(@PathVariable Integer id, Model model) {
		model.addAttribute("customer", customerService.getCustomerById(id));
		return "update-customer";
	}

	// Update Customer
	@PostMapping("/update")
	public String updateCustomer(@ModelAttribute Customer customer) {
		customerService.updateCustomer(customer);
		return "redirect:/customers";
	}

	// Delete Customer
	@GetMapping("/delete/{id}")
	public String deleteCustomer(@PathVariable Integer id) {

		customerService.deleteCustomer(id);

		return "redirect:/customers";
	}

}