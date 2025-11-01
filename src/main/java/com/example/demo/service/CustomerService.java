package com.example.demo.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.demo.entity.Customer;

public interface CustomerService {

	public Customer insertCustomers(Customer customer);

	public Customer UpdatessCustomers(Customer customer);

	public Customer createdOrUpdatessCustomers(Customer customer);

	public Customer getByCustomersId(Long id);

	public List<Customer> getByAllCustm();

	public Page<Customer> getcusbypagination(int page, int size, String sortField, String sortOrder);

}
