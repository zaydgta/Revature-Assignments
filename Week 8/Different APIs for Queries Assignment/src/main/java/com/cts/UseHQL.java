package com.cts;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Component;

import com.cts.entity.Employee;
import com.cts.persistence.HibernateUtil;

@Component
public class UseHQL {

    private final HibernateUtil hibernateUtil;

    public UseHQL(HibernateUtil hibernateUtil) {
        this.hibernateUtil = hibernateUtil;
    }

    /** 1. Retrieve all employees. */
    public List<Employee> findAllEmployees() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Employee e", Employee.class)
                    .getResultList();
        }
    }

    /** 2. Retrieve employees whose salary is greater than ₹40,000. */
    public List<Employee> findEmployeesWithSalaryAbove40000() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "from Employee e where e.salary > :salary", Employee.class)
                    .setParameter("salary", 40000.0)
                    .getResultList();
        }
    }

    /** 3. Retrieve employees whose first name is Rahul. */
    public List<Employee> findEmployeesNamedRahul() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "from Employee e where e.firstName = :firstName", Employee.class)
                    .setParameter("firstName", "Rahul")
                    .getResultList();
        }
    }

    /** 4. Retrieve all employees ordered by salary, highest first. */
    public List<Employee> findAllEmployeesBySalaryDescending() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "from Employee e order by e.salary desc", Employee.class)
                    .getResultList();
        }
    }

    /** 5. Return maximum, minimum, and average salary, in that order. */
    public Object[] getSalaryAggregates() {
        try (Session session = hibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "select max(e.salary), min(e.salary), avg(e.salary) from Employee e",
                            Object[].class)
                    .getSingleResult();
        }
    }
}
