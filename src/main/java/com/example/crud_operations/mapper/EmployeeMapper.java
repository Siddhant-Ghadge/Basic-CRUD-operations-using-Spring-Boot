package com.example.crud_operations.mapper;

import com.example.crud_operations.dto.EmployeeRequestDto;
import com.example.crud_operations.dto.EmployeeResponseDto;
import com.example.crud_operations.entity.Employee;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequestDto dto) {
        Employee employee = new Employee();
        employee.setId(dto.getId());
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());
        return employee;
    }

    public EmployeeResponseDto toDto(Optional<Employee> employee) {
        EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
        employeeResponseDto.setId(employee.get().getId());
        employeeResponseDto.setName(employee.get().getName());
        employeeResponseDto.setSalary(String.valueOf(employee.get().getSalary()));
        return employeeResponseDto;
    }


    public List<EmployeeResponseDto> toList(List<Employee> empList) {
        List<EmployeeResponseDto> dtoList = new ArrayList<>();

        for(Employee employee : empList){
            EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
            employeeResponseDto.setId(employee.getId());
            employeeResponseDto.setName(employee.getName());
            employeeResponseDto.setSalary(String.valueOf(employee.getSalary()));
            dtoList.add(employeeResponseDto);
        }

        return dtoList;
    }
}
