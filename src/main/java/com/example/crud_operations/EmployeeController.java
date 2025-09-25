package com.example.crud_operations;

import com.example.crud_operations.dto.EmployeeRequestDto;
import com.example.crud_operations.dto.EmployeeResponseDto;
import com.example.crud_operations.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/employees")
@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/add")
    public ResponseEntity<String> addEmployee(@RequestBody EmployeeRequestDto dto){
        boolean isAdded = service.insertRecord(dto);
        if(isAdded) {
           return ResponseEntity.status(HttpStatus.CREATED).body("Employee successfully inserted");
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Unable to create employee");
        }
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateEmployee(@RequestBody EmployeeRequestDto dto){
        if(service.updateRecord(dto)) {
            return ResponseEntity.status(HttpStatus.CREATED).body("Employee successfully inserted");
        }else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Unable to create employee");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id){
        if (service.deleteRecord(id)){
            return ResponseEntity.status(HttpStatus.OK).body("Employee deleted successfully");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee deleted successfully");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getById(@PathVariable int id){
        if(service.selectById(id) != null){
            return ResponseEntity.status(HttpStatus.OK).body(service.selectById(id));
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDto>> GetAll(){
        if(service.selectAll()!=null){
            return ResponseEntity.status(HttpStatus.OK).body(service.selectAll());
        }else{
            return ResponseEntity.status(HttpStatus.OK).body(null);
        }
    }
}
