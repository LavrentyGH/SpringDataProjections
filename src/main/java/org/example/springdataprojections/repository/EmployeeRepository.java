package org.example.springdataprojections.repository;

import org.example.springdataprojections.model.Employee;
import org.example.springdataprojections.projection.EmployeeProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT e.firstName || ' ' || e.lastName as fullName, e.position as position, e.department.name as departmentName FROM Employee e ")
    Optional<EmployeeProjection> findById(long id);

    List<Employee> findByLastName(String lastName);

    List<Employee> findByPosition(String position);

    List<Employee> findBySalaryGreaterThan(BigDecimal salary);

    List<Employee> findByFirstNameAndLastName(String firstName, String lastName);

    @Query("SELECT e FROM Employee e WHERE e.department.name = :departmentName")
    List<Employee> findByDepartmentName(@Param("departmentName") String departmentName);

    List<Employee> findBySalaryBetween(BigDecimal minSalary, BigDecimal maxSalary);

    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department.id = :departmentId")
    long countByDepartmentId(@Param("departmentId") Long departmentId);

    List<Employee> findByDepartmentId(Long departmentId);
}
