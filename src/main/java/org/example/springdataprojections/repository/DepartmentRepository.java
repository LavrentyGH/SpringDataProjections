package org.example.springdataprojections.repository;

import org.example.springdataprojections.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    Optional<Department> findByName(String name);

    boolean existsByName(String name);

    List<Department> findByNameContaining(String namePart);

    void deleteByName(String name);

    @Query("SELECT d FROM Department d WHERE SIZE(d.employees) > :employeeCount")
    List<Department> findDepartmentsWithMoreThanEmployees(@Param("employeeCount") int employeeCount);

    @Query("SELECT d FROM Department d ORDER BY SIZE(d.employees) DESC")
    List<Department> findDepartmentsOrderByEmployeeCountDesc();
}
