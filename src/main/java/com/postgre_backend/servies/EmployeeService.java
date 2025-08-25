package com.postgre_backend.servies;

import com.postgre_backend.dto.EmployeeDto;
import com.postgre_backend.entity.Employee;

import java.util.List;

public interface EmployeeService {
    EmployeeDto addEmployee(EmployeeDto employeeDto);

    EmployeeDto updateEmployee( Long id, EmployeeDto UpdatedEmployeeDto);

    EmployeeDto getEmployeeById(long id);
    List<EmployeeDto> getAllEmployees();
    void deleteEmployee(long id);
}
