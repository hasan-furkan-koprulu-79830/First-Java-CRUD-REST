package com.example.crudwithvaadin;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

	private final CustomerRepository repository;

	public CustomerRestController(CustomerRepository repository) {
		this.repository = repository;
	}

	// Return all customers, or only the ones that match the name
	@GetMapping
	public List<Customer> getCustomers(@RequestParam(required = false) String name) {
		if (name != null && !name.trim().isEmpty()) {
			return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
		}
		return repository.findAll();
	}

	// Return one customer or a 404 error
	@GetMapping("/{id}")
	public ResponseEntity<?> getCustomer(@PathVariable Long id) {
		Optional<Customer> result = repository.findById(id);
		if (result.isEmpty()) {
			HashMap<String, String> error = new HashMap<>();
			error.put("error", "Customer with id " + id + " not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
		}
		return ResponseEntity.ok(result.get());
	}

	// Create a new customer and ignore any id sent by the client
	@PostMapping
	public ResponseEntity<?> createCustomer(@RequestBody Customer customer) {
		// First name and last name are required
		if (isBlank(customer.getFirstName()) || isBlank(customer.getLastName())) {
			HashMap<String, String> error = new HashMap<>();
			error.put("error", "First name and last name are required");
			return ResponseEntity.badRequest().body(error);
		}
		Customer newCustomer = new Customer(customer.getFirstName(), customer.getLastName(), customer.getEmail());
		Customer savedCustomer = repository.save(newCustomer);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomer);
	}

	// Update a customer or return an error
	@PutMapping("/{id}")
	public ResponseEntity<?> updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
		Optional<Customer> result = repository.findById(id);
		if (result.isEmpty()) {
			HashMap<String, String> error = new HashMap<>();
			error.put("error", "Customer with id " + id + " not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
		}
		// First name and last name are required
		if (isBlank(customer.getFirstName()) || isBlank(customer.getLastName())) {
			HashMap<String, String> error = new HashMap<>();
			error.put("error", "First name and last name are required");
			return ResponseEntity.badRequest().body(error);
		}
		Customer existingCustomer = result.get();
		existingCustomer.setFirstName(customer.getFirstName());
		existingCustomer.setLastName(customer.getLastName());
		existingCustomer.setEmail(customer.getEmail());
		Customer updatedCustomer = repository.save(existingCustomer);
		return ResponseEntity.ok(updatedCustomer);
	}

	// Delete a customer or return a 404 error
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
		Optional<Customer> result = repository.findById(id);
		if (result.isEmpty()) {
			HashMap<String, String> error = new HashMap<>();
			error.put("error", "Customer with id " + id + " not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
		}
		repository.delete(result.get());
		return ResponseEntity.noContent().build();
	}

	// Small helper to check if a text is empty
	private boolean isBlank(String text) {
		return text == null || text.trim().isEmpty();
	}
}
