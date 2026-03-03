package org.example.springdataprojections.service;

import lombok.RequiredArgsConstructor;
import org.example.springdataprojections.dto.CreateDepartmentRequest;
import org.example.springdataprojections.dto.DepartmentDto;
import org.example.springdataprojections.exception.DuplicateResourceException;
import org.example.springdataprojections.exception.ResourceNotFoundException;
import org.example.springdataprojections.mapper.EntityMapper;
import org.example.springdataprojections.model.Department;
import org.example.springdataprojections.repository.DepartmentRepository;
import org.example.springdataprojections.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DepartmentServiceImpl {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EntityMapper entityMapper;

    public DepartmentDto createDepartment(CreateDepartmentRequest request) {
        // Check if department with same name already exists
        if (departmentRepository.findByName(request.getName()).isPresent()) {
            throw new DuplicateResourceException(
                    "Department with name '" + request.getName() + "' already exists");
        }

        Department department = new Department();
        department.setName(request.getName());

        Department savedDepartment = departmentRepository.save(department);
        return entityMapper.toDepartmentDto(savedDepartment);
    }

    @Transactional(readOnly = true)
    public DepartmentDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + id));
        return entityMapper.toDepartmentDto(department);
    }

    @Transactional(readOnly = true)
    public List<DepartmentDto> getAllDepartments() {
        return entityMapper.toDepartmentDtoList(departmentRepository.findAll());
    }

    public DepartmentDto updateDepartment(Long id, CreateDepartmentRequest request) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + id));

        departmentRepository.findByName(request.getName())
                .ifPresent(existingDept -> {
                    if (!existingDept.getId().equals(id)) {
                        throw new DuplicateResourceException(
                                "Department with name '" + request.getName() + "' already exists");
                    }
                });

        department.setName(request.getName());

        Department updatedDepartment = departmentRepository.save(department);
        return entityMapper.toDepartmentDto(updatedDepartment);
    }

    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + id));

        long employeeCount = employeeRepository.countByDepartmentId(id);
        if (employeeCount > 0) {
            throw new IllegalStateException(
                    "Cannot delete department with id: " + id + " because it has " +
                            employeeCount + " employees assigned");
        }

        departmentRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public DepartmentDto getDepartmentByName(String name) {
        Department department = departmentRepository.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with name: " + name));
        return entityMapper.toDepartmentDto(department);
    }

    @Transactional(readOnly = true)
    public List<DepartmentDto> searchDepartmentsByName(String namePart) {
        return entityMapper.toDepartmentDtoList(
                departmentRepository.findByNameContaining(namePart));
    }

    @Transactional(readOnly = true)
    public long getEmployeeCountByDepartment(Long departmentId) {
        if (!departmentRepository.existsById(departmentId)) {
            throw new ResourceNotFoundException("Department not found with id: " + departmentId);
        }
        return employeeRepository.countByDepartmentId(departmentId);
    }
}
