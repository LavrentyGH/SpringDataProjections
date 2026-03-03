package org.example.springdataprojections.service;

import lombok.RequiredArgsConstructor;
import org.example.springdataprojections.dto.CreateEmployeeRequest;
import org.example.springdataprojections.dto.EmployeeDto;
import org.example.springdataprojections.exception.ResourceNotFoundException;
import org.example.springdataprojections.mapper.EntityMapper;
import org.example.springdataprojections.model.Department;
import org.example.springdataprojections.model.Employee;
import org.example.springdataprojections.projection.EmployeeProjection;
import org.example.springdataprojections.repository.DepartmentRepository;
import org.example.springdataprojections.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeServiceImpl {
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EntityMapper entityMapper;

    public EmployeeDto createEmployee(CreateEmployeeRequest request) {
        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + request.getDepartmentId()));

        Employee employee = new Employee();
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setPosition(request.getPosition());
        employee.setSalary(request.getSalary());
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);
        return entityMapper.toEmployeeDto(savedEmployee);
    }

    @Transactional(readOnly = true)
    public EmployeeProjection getEmployeeProjection(long id) {
         return employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee with " + id + " not found"));
    }

    @Transactional(readOnly = true)
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));
        return entityMapper.toEmployeeDto(employee);
    }

    @Transactional(readOnly = true)
    public List<EmployeeDto> getAllEmployees() {
        return entityMapper.toEmployeeDtoList(employeeRepository.findAll());
    }

    public EmployeeDto updateEmployee(Long id, CreateEmployeeRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + request.getDepartmentId()));

        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setPosition(request.getPosition());
        employee.setSalary(request.getSalary());
        employee.setDepartment(department);

        Employee updatedEmployee = employeeRepository.save(employee);
        return entityMapper.toEmployeeDto(updatedEmployee);
    }

    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<EmployeeDto> getEmployeesByDepartment(Long departmentId) {
        if (!departmentRepository.existsById(departmentId)) {
            throw new ResourceNotFoundException("Department not found with id: " + departmentId);
        }
        return entityMapper.toEmployeeDtoList(employeeRepository.findByDepartmentId(departmentId));
    }

    @Transactional(readOnly = true)
    public List<EmployeeDto> getEmployeesByPosition(String position) {
        return entityMapper.toEmployeeDtoList(employeeRepository.findByPosition(position));
    }

    @Transactional(readOnly = true)
    public List<EmployeeDto> getEmployeesWithSalaryGreaterThan(BigDecimal salary) {
        return entityMapper.toEmployeeDtoList(employeeRepository.findBySalaryGreaterThan(salary));
    }
}
