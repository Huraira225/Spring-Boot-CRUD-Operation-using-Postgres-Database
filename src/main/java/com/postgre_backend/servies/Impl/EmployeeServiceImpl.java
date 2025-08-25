package com.postgre_backend.servies.Impl;

import com.postgre_backend.dto.EmployeeDto;
import com.postgre_backend.entity.Employee;
import com.postgre_backend.exception.ResourceNotFoundException;
import com.postgre_backend.mapper.EmployeeMapper;
import com.postgre_backend.respository.EmployeeRepository;
import com.postgre_backend.servies.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;
    @Override
    public EmployeeDto addEmployee(EmployeeDto employeeDto) {

        Employee employee = EmployeeMapper.toEmployee(employeeDto);
        Employee savedEmployee =employeeRepository.save(employee);
        return EmployeeMapper.toEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto UpdatedEmployeeDto) {
       Employee employee= employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee is not exist with given id"+id));

       employee.setFirstName(UpdatedEmployeeDto.getFirstName());
       employee.setLastName(UpdatedEmployeeDto.getLastName());
       employee.setEmail(UpdatedEmployeeDto.getEmail());
    //   Employee updatedEmployeeObj =employeeRepository.save(employee);
       return EmployeeMapper.toEmployeeDto(employeeRepository.save(employee));
    }


    @Override
    public EmployeeDto getEmployeeById(long id) {
        Employee employee =employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        return EmployeeMapper.toEmployeeDto(employee);
    }


    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees= employeeRepository.findAll();
        return employees.stream().map(EmployeeMapper::toEmployeeDto).collect(Collectors.toList());
    }

    @Override
    public void deleteEmployee(long id) {

        Employee employee= employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee is not exist with given id"+id));

        employeeRepository.deleteById(id);
    }
}
