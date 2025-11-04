package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Employee;
import com.example.demo.service.myservice;

@RestController
public class mycontroller {
	
	@Autowired
	myservice myse;
	
	@GetMapping("/getAll")
	public List<Employee> getALLEmp() {
		return myse.getall();
	}
	
	@GetMapping("/getbyid/{id}")
	public Employee getEleById(@PathVariable int id) {
		return myse.getEleById(id);
	}
	@PostMapping("/insert")
	public Employee insert(@RequestBody Employee e) {
		return myse.insert(e);
	}
	@PutMapping("/update/{id}")
	public Employee updatebyId(@PathVariable int  id, @RequestBody Employee e) {
		return myse.updatebyId(id, e);
	}
	@DeleteMapping("/delete/{id}")
	public void deletebyID(@PathVariable int id) {
		myse.deletebyid(id);
	}
}
