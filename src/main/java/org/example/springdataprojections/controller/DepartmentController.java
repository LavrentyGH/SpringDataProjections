package org.example.springdataprojections.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.springdataprojections.dto.CreateDepartmentRequest;
import org.example.springdataprojections.dto.DepartmentDto;
import org.example.springdataprojections.service.DepartmentServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/department")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentServiceImpl departmentService;

    @PostMapping("/departments")
    public ResponseEntity<DepartmentDto> createDepartment(@Valid @RequestBody CreateDepartmentRequest request) {
        DepartmentDto createdDepartment = departmentService.createDepartment(request);
        return new ResponseEntity<>(createdDepartment, HttpStatus.CREATED);
    }

    @GetMapping("/departments/{id}")
    public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable Long id) {
        DepartmentDto department = departmentService.getDepartmentById(id);
        return ResponseEntity.ok(department);
    }

    @GetMapping("/departments")
    public ResponseEntity<List<DepartmentDto>> getAllDepartments() {
        List<DepartmentDto> departments = departmentService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }

    @PutMapping("/departments/{id}")
    public ResponseEntity<DepartmentDto> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody CreateDepartmentRequest request) {
        DepartmentDto updatedDepartment = departmentService.updateDepartment(id, request);
        return ResponseEntity.ok(updatedDepartment);
    }

    @DeleteMapping("/departments/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/departments/search")
    public ResponseEntity<DepartmentDto> getDepartmentByName(@RequestParam String name) {
        DepartmentDto department = departmentService.getDepartmentByName(name);
        return ResponseEntity.ok(department);
    }

    @GetMapping("/departments/search/containing")
    public ResponseEntity<List<DepartmentDto>> searchDepartmentsByName(@RequestParam String namePart) {
        List<DepartmentDto> departments = departmentService.searchDepartmentsByName(namePart);
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/departments/{departmentId}/employees/count")
    public ResponseEntity<Long> getEmployeeCountByDepartment(@PathVariable Long departmentId) {
        long count = departmentService.getEmployeeCountByDepartment(departmentId);
        return ResponseEntity.ok(count);
    }
}
