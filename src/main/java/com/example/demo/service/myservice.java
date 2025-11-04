package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmpRepository;

@Service
public class myservice {
	
	@Autowired
	EmpRepository empr;
	
	public List<Employee> getall() {
		return empr.findAll();
	}
	
	public Employee getEleById(int id) {
		return empr.findById(id).orElse(null);
	}
	
	public Employee insert(Employee e) {
		return empr.save(e);
	}
	
	public Employee updatebyId(int id, Employee emp) {
		Employee e = empr.findById(id).orElse(null);
		e.setName(emp.getName());
		e.setSalary(emp.getSalary());
		return empr.save(e);
	}
	public void deletebyid(int id) {
		empr.deleteById(id);
	}
}
