package com.employee.EmployeeApp;


import com.employee.EmployeeApp.dto.EmployeeRequestDTO;
import com.employee.EmployeeApp.mapper.EmployeeMapper;
import com.employee.EmployeeApp.model.Employee;
import com.employee.EmployeeApp.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

	@Mock
	private EmployeeMapper employeeMapper;

	@InjectMocks
	private EmployeeService employeeService;

	@Test
    void testAddEmployee() {
        EmployeeRequestDTO request = new EmployeeRequestDTO();
        request.setName("Harshita");
        request.setDepartment("Engineering");
        request.setSalary(75000);

        employeeService.addEmployee(request);

        verify(employeeMapper).insertEmployee(any(Employee.class));
    }

	@Test
    void testUpdateEmployee() {
        int employeeId = 1;
        EmployeeRequestDTO request = new EmployeeRequestDTO();
        request.setName("Harshita Updated");
        request.setDepartment("Engineering");
        request.setSalary(80000);

        employeeService.updateEmployee(employeeId, request);

        verify(employeeMapper).updateEmployee(any(Employee.class));
    }

	@Test
	void testDeleteEmployee() {
		int employeeId = 1;
		employeeService.deleteEmployee(employeeId);
		verify(employeeMapper).deleteEmployee(employeeId);
	}
}
