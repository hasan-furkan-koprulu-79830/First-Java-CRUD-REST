package com.example.crudwithvaadin;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

	// Return basic information about this application
	@GetMapping("/api/info")
	public HashMap<String, String> getInfo() {
		HashMap<String, String> info = new HashMap<>();
		info.put("studentId", "79830");
		info.put("applicationName", "First-Java-CRUD-REST");
		info.put("version", "1.0.0");
		return info;
	}
}
