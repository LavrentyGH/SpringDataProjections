package org.example.springdataprojections.mapper;

import org.example.springdataprojections.dto.DepartmentDto;
import org.example.springdataprojections.dto.EmployeeDto;
import org.example.springdataprojections.model.Department;
import org.example.springdataprojections.model.Employee;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EntityMapper {
    public EmployeeDto toEmployeeDto(Employee employee) {
        if (employee == null) return null;

        return EmployeeDto.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .position(employee.getPosition())
                .salary(employee.getSalary())
                .departmentId(employee.getDepartment() != null ? employee.getDepartment().getId() : null)
                .departmentName(employee.getDepartment() != null ? employee.getDepartment().getName() : null)
                .build();
    }

    public List<EmployeeDto> toEmployeeDtoList(List<Employee> employees) {
        return employees.stream()
                .map(this::toEmployeeDto)
                .collect(Collectors.toList());
    }

    public DepartmentDto toDepartmentDto(Department department) {
        if (department == null) return null;

        return DepartmentDto.builder()
                .id(department.getId())
                .name(department.getName())
                .employees(toEmployeeDtoList(department.getEmployees()))
                .employeeCount(department.getEmployees() != null ? (long) department.getEmployees().size() : 0L)
                .build();
    }

    public List<DepartmentDto> toDepartmentDtoList(List<Department> departments) {
        return departments.stream()
                .map(this::toDepartmentDto)
                .collect(Collectors.toList());
    }
}
