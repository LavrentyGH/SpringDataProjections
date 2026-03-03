package org.example.springdataprojections.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.springdataprojections.dto.CreateEmployeeRequest;
import org.example.springdataprojections.dto.EmployeeDto;
import org.example.springdataprojections.projection.EmployeeProjection;
import org.example.springdataprojections.service.EmployeeServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeServiceImpl employeeService;

    @PostMapping()
    public ResponseEntity<EmployeeDto> createEmployee(@Valid @RequestBody CreateEmployeeRequest request) {
        EmployeeDto createdEmployee = employeeService.createEmployee(request);
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id) {
        EmployeeDto employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @GetMapping()
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody CreateEmployeeRequest request) {
        EmployeeDto updatedEmployee = employeeService.updateEmployee(id, request);
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/departments/{departmentId}/employees")
    public ResponseEntity<List<EmployeeDto>> getEmployeesByDepartment(@PathVariable Long departmentId) {
        List<EmployeeDto> employees = employeeService.getEmployeesByDepartment(departmentId);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/position/{position}")
    public ResponseEntity<List<EmployeeDto>> getEmployeesByPosition(@PathVariable String position) {
        List<EmployeeDto> employees = employeeService.getEmployeesByPosition(position);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/salary")
    public ResponseEntity<List<EmployeeDto>> getEmployeesWithSalaryGreaterThan(
            @RequestParam BigDecimal minSalary) {
        List<EmployeeDto> employees = employeeService.getEmployeesWithSalaryGreaterThan(minSalary);
        return ResponseEntity.ok(employees);
    }
    @GetMapping("/projections/{id}")
    public ResponseEntity<EmployeeProjection> getAllEmployeeProjections(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeProjection(id));
    }
}
