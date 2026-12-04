package com.example.crudwithvaadin;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerStatisticsController {

	private final CustomerRepository repository;

	public CustomerStatisticsController(CustomerRepository repository) {
		this.repository = repository;
	}

	// Return the number of customers and the partner student id
	@GetMapping("/api/customers/statistics")
	public HashMap<String, Object> getStatistics() {
		HashMap<String, Object> statistics = new HashMap<>();
		statistics.put("totalCustomers", repository.count());
		statistics.put("contributorStudentId", "79881");
		return statistics;
	}
}
