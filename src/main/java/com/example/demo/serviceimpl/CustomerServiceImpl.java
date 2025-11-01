package com.example.demo.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Customer;
import com.example.demo.entitymongo.Customermongo;
import com.example.demo.exception.CustomerIdNotFoundException;
import com.example.demo.exception.InternalServerException;
import com.example.demo.repoitory.CustomerRepoo;
import com.example.demo.repoitorymongo.MongoCustomerRepoo;
import com.example.demo.service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepoo customerRepoo;
	@Autowired
	 private MongoCustomerRepoo mongoCustomerRepoo;

	@Override
	public Customer insertCustomers(Customer customer) {

		try {
			//saved to mysql db
			
			Customer cus = customerRepoo.save(customer);
		
			 // Convert to MongoDB object
	        Customermongo mongoCustomer = new Customermongo();
	        mongoCustomer.setName(cus.getName());
	        mongoCustomer.setEmail(cus.getEmail());
	        
	        // Save to MongoDB
	        mongoCustomerRepoo.save(mongoCustomer);

			return cus;
		} catch (Exception e) {
			throw new InternalServerException("Failed to insert customer");
		}
	}

	@Override
	public Customer UpdatessCustomers(Customer customer) {

		 try {
		        return customerRepoo.save(customer);
		    } catch (Exception e) {
		        throw new InternalServerException("Failed to update customer");
		    }
	}

	@Override
	public Customer createdOrUpdatessCustomers(Customer customer) {
       try {
		if (customer.getId() == null) {

			customerRepoo.save(customer);

		} else {

			Optional<Customer> byId = customerRepoo.findById(customer.getId());
			if (byId.isPresent()) {
				Customer existData = byId.get();
				existData.setName(customer.getName());
				existData.setEmail(customer.getEmail());
				customerRepoo.save(existData);

			} else {

				throw new CustomerIdNotFoundException("Custmer Not Found");
			}
		}
		return customer;
       }catch (CustomerIdNotFoundException e) {
           throw e; // pass through specific exception
       } catch (Exception e) {
           throw new InternalServerException("Failed to save or update customer");
       }
   }


	@Override
	public Customer getByCustomersId(Long id) {
		Optional<Customer> byId = customerRepoo.findById(id);
		if(!byId.isPresent()) {
			
			throw new CustomerIdNotFoundException("Custmer Id Not Found");
		}
		return byId.get();
	}

	@Override
	public List<Customer> getByAllCustm() {
		List<Customer> list = customerRepoo.findAll();
		
		return list;
	}

	@Override
	public Page<Customer> getcusbypagination(int page, int size, String sortField, String sortOrder) {
		Sort sort = sortOrder.equalsIgnoreCase("asc")? Sort.by(sortField).ascending():Sort.by(sortField).descending();
		PageRequest request = PageRequest.of(page, size,sort);
		return customerRepoo.findAll(request);
		
	}


}

