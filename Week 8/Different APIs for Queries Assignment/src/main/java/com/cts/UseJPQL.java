package com.cts;

import java.util.List;

import org.springframework.stereotype.Component;

import com.cts.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Component
public class UseJPQL {

    @PersistenceContext
    private EntityManager entityManager;

    /** 1. Retrieve all employee records. */
    public List<Employee> findAllEmployees() {
        return entityManager
                .createQuery("SELECT e FROM Employee e", Employee.class)
                .getResultList();
    }

    /** 2. Retrieve employees whose salary is between 30,000 and 60,000. */
    public List<Employee> findEmployeesBySalaryRange() {
        return entityManager
                .createQuery(
                        "SELECT e FROM Employee e WHERE e.salary BETWEEN :minimum AND :maximum",
                        Employee.class)
                .setParameter("minimum", 30000.0)
                .setParameter("maximum", 60000.0)
                .getResultList();
    }

    /** 3. Retrieve employees whose first name starts with A. */
    public List<Employee> findEmployeesWhoseFirstNameStartsWithA() {
        return entityManager
                .createQuery("SELECT e FROM Employee e WHERE e.firstName LIKE 'A%'", Employee.class)
                .getResultList();
    }

    /** 4. Return the total number of employees. */
    public Long countEmployees() {
        return entityManager
                .createQuery("SELECT COUNT(e) FROM Employee e", Long.class)
                .getSingleResult();
    }

    /** 5. Return each employee's first name and salary. */
    public List<Object[]> findEmployeeFirstNamesAndSalaries() {
        return entityManager
                .createQuery("SELECT e.firstName, e.salary FROM Employee e", Object[].class)
                .getResultList();
    }
}
