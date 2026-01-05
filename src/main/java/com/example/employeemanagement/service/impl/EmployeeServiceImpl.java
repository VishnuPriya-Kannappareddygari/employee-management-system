package com.example.employeemanagement.service.impl;


import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
    @Service
    public class EmployeeServiceImpl implements EmployeeService {

        @Autowired
        private EmployeeRepository employeeRepository;

        @Override
        public Employee saveEmployee(Employee employee) {
            return employeeRepository.save(employee);
        }

        @Override
        public List<Employee> getAllEmployees() {
            return employeeRepository.findAll();
        }

        @Override
        public Optional<Employee> getEmployeeById(Long id) {
            return employeeRepository.findById(id);
        }

        @Override
        public Employee updateEmployee(Long id, Employee updatedEmployee) {
            return employeeRepository.findById(id).map(existingEmployee -> {
                existingEmployee.setName(updatedEmployee.getName());
                existingEmployee.setEmail(updatedEmployee.getEmail());
                existingEmployee.setDepartment(updatedEmployee.getDepartment());
                return employeeRepository.save(existingEmployee);
            }).orElse(null);
        }

        @Override
        public void deleteEmployee(Long id) {
            employeeRepository.deleteById(id);
        }
    }

