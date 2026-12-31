package com.cts;

import java.util.List;

import org.springframework.stereotype.Component;

import com.cts.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@Component
public class UseCriteriaAPI {

    @PersistenceContext
    private EntityManager entityManager;

    /** 1. Retrieve all employee records with Criteria API. */
    public List<Employee> findAllEmployees() {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Employee> criteriaQuery = criteriaBuilder.createQuery(Employee.class);
        Root<Employee> employee = criteriaQuery.from(Employee.class);

        criteriaQuery.select(employee);
        return entityManager.createQuery(criteriaQuery).getResultList();
    }

    /** 2. Retrieve employees whose salary is greater than 50,000. */
    public List<Employee> findHighPaidEmployees() {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Employee> criteriaQuery = criteriaBuilder.createQuery(Employee.class);
        Root<Employee> employee = criteriaQuery.from(Employee.class);

        criteriaQuery.select(employee)
                .where(criteriaBuilder.gt(employee.<Number>get("salary"), 50000));
        return entityManager.createQuery(criteriaQuery).getResultList();
    }

    /** 3. Retrieve employees whose first name is Priya. */
    public List<Employee> findEmployeesNamedPriya() {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Employee> criteriaQuery = criteriaBuilder.createQuery(Employee.class);
        Root<Employee> employee = criteriaQuery.from(Employee.class);

        criteriaQuery.select(employee)
                .where(criteriaBuilder.equal(employee.get("firstName"), "Priya"));
        return entityManager.createQuery(criteriaQuery).getResultList();
    }

    /** 4. Retrieve employees ordered by salary, highest first. */
    public List<Employee> findAllEmployeesBySalaryDescending() {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Employee> criteriaQuery = criteriaBuilder.createQuery(Employee.class);
        Root<Employee> employee = criteriaQuery.from(Employee.class);

        criteriaQuery.select(employee)
                .orderBy(criteriaBuilder.desc(employee.get("salary")));
        return entityManager.createQuery(criteriaQuery).getResultList();
    }

    /** 5. Calculate the average salary with Criteria API. */
    public Double getAverageSalary() {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Double> criteriaQuery = criteriaBuilder.createQuery(Double.class);
        Root<Employee> employee = criteriaQuery.from(Employee.class);

        criteriaQuery.select(criteriaBuilder.avg(employee.<Number>get("salary")));
        return entityManager.createQuery(criteriaQuery).getSingleResult();
    }
}
