package com.employee.EmployeeApp.service;

import com.employee.EmployeeApp.dto.EmployeeRequestDTO;
import com.employee.EmployeeApp.mapper.EmployeeMapper;
import com.employee.EmployeeApp.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    public void addEmployee(EmployeeRequestDTO dto) {
        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setDepartment(dto.getDepartment());
        emp.setSalary(dto.getSalary());
        employeeMapper.insertEmployee(emp);
    }

    public void updateEmployee(int id, EmployeeRequestDTO dto) {
        Employee emp = new Employee();
        emp.setId(id);
        emp.setName(dto.getName());
        emp.setDepartment(dto.getDepartment());
        emp.setSalary(dto.getSalary());
        employeeMapper.updateEmployee(emp);
    }

    public void deleteEmployee(int id) {
        employeeMapper.deleteEmployee(id);
    }
}
