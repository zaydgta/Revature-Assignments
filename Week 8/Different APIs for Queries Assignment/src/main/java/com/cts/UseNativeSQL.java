package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Component;

import com.cts.entity.Employee;
import com.cts.persistence.HibernateUtil;

@Component
public class UseNativeSQL {

    private final HibernateUtil hibernateUtil;

    public UseNativeSQL(HibernateUtil hibernateUtil) {
        this.hibernateUtil = hibernateUtil;
    }

    /** 1. Retrieve all employees from employee_table. */
    public List<Employee> findAllEmployees() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createNativeQuery(
                            "SELECT * FROM employee_table", Employee.class)
                    .getResultList();
        }
    }

    /** 2. Retrieve employees whose salary is greater than 50,000. */
    public List<Employee> findHighPaidEmployees() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createNativeQuery(
                            "SELECT * FROM employee_table WHERE salary > :salary", Employee.class)
                    .setParameter("salary", 50000.0)
                    .getResultList();
        }
    }

    /** 3. Retrieve employees whose last name is Sharma. */
    public List<Employee> findEmployeesByLastName() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createNativeQuery(
                            "SELECT * FROM employee_table WHERE last_name = :lastName", Employee.class)
                    .setParameter("lastName", "Sharma")
                    .getResultList();
        }
    }

    /** 4. Retrieve employees ordered by salary, lowest first. */
    public List<Employee> findAllEmployeesBySalaryAscending() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createNativeQuery(
                            "SELECT * FROM employee_table ORDER BY salary ASC", Employee.class)
                    .getResultList();
        }
    }

    /** 5. Return total salary followed by average salary. */
    public Object[] getSalaryTotalAndAverage() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return (Object[]) session.createNativeQuery(
                            "SELECT SUM(salary), AVG(salary) FROM employee_table")
                    .getSingleResult();
        }
    }
}
