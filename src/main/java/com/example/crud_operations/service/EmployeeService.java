package com.example.crud_operations.service;

import com.example.crud_operations.dto.EmployeeRequestDto;
import com.example.crud_operations.dto.EmployeeResponseDto;
import com.example.crud_operations.entity.Employee;
import com.example.crud_operations.mapper.EmployeeMapper;
import com.example.crud_operations.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    public static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    @Autowired
    private EmployeeMapper mapper;

    @Autowired
    private EmployeeRepository repository;

    public boolean insertRecord(EmployeeRequestDto dto) {
        try {
            Employee employee = mapper.toEntity(dto);
            repository.save(employee);
            logger.info("Inserting employee: {}", dto);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            logger.error("Error while inserting employee");
        }
        return false;
    }

    public boolean updateRecord(EmployeeRequestDto dto) {
        try {
            Employee employee = mapper.toEntity(dto);
            repository.save(employee);
            logger.info("Updating employee: {}", dto);
            return true;
        }catch (Exception e){
            e.printStackTrace();
            logger.error("Error while updating employee");
        }
        return false;
    }

    public boolean deleteRecord(int id) {
        try{
            repository.deleteById(id);
            logger.info("Deleting employee: {}", id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error while deleting employee");
        }
        return false;
    }

    public EmployeeResponseDto selectById(int id) {
        try {
            Optional<Employee> employee = repository.findById(id);
            if(employee.isPresent()){
                EmployeeResponseDto dto = mapper.toDto(employee);
                logger.info("Selecting employee: {}", dto);
                return dto;
            }
        }catch (Exception e){
            e.printStackTrace();
            logger.error("Error while selecting employee");
        }
        return null;
    }

    public List<EmployeeResponseDto> selectAll() {
        try {
            List<Employee> empList = repository.findAll();
            if (empList != null){
                List<EmployeeResponseDto> dtoList = mapper.toList(empList);
                logger.info("List retrieved successfully: {}", dtoList);
                return dtoList;
            }
        }catch (Exception e){
            e.printStackTrace();
            logger.error("Error while retrieving employees");
        }
        return null;
    }
}
