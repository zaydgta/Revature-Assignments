package com.cts;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main {

    private static final String ANSI_BLUE = "\u001B[34m";
    private static final String ANSI_YELLOW = "\u001B[33m";
    private static final String ANSI_GREEN = "\u001B[32m";
    private static final String ANSI_RED = "\u001B[31m";
    private static final String ANSI_RESET = "\u001B[0m";

    public static void main(String[] args) {
        // Start Spring Boot and create the application context.
        ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);

        // Retrieve the components that runs the different queries.
        UseHQL useHQL = context.getBean(UseHQL.class);
        UseNativeSQL useNativeSQL = context.getBean(UseNativeSQL.class);
        UseJPQL useJPQL = context.getBean(UseJPQL.class);
        UseCriteriaAPI useCriteriaAPI = context.getBean(UseCriteriaAPI.class);

        // Query type: HQL (Hibernate Query Language).
        // Print the HQL all-employees query heading.
        printBlue("HQL: all employees:");
        useHQL.findAllEmployees().forEach(Main::printBlue);
        System.out.println();

        // Print the HQL salary-filter query heading.
        printBlue("HQL: employees with salary above 40000:");
        useHQL.findEmployeesWithSalaryAbove40000().forEach(Main::printBlue);
        System.out.println();

        // Print the HQL first-name query heading.
        printBlue("HQL: employees named Rahul:");
        useHQL.findEmployeesNamedRahul().forEach(Main::printBlue);
        System.out.println();

        // Print the HQL salary-sort query heading.
        printBlue("HQL: employees ordered by salary descending:");
        useHQL.findAllEmployeesBySalaryDescending().forEach(Main::printBlue);
        System.out.println();

        // Print the HQL salary-aggregate query heading.
        printBlue("HQL salary aggregates (maximum, minimum, average):");
        printBlue(Arrays.toString(useHQL.getSalaryAggregates()));
        System.out.println();

        // Query type: native SQL through Hibernate's createNativeQuery().
        // Print the native SQL all-employees query heading.
        printRed("Native SQL: all employees:");
        useNativeSQL.findAllEmployees().forEach(Main::printRed);
        System.out.println();

        // Print the native SQL salary-filter query heading.
        printRed("Native SQL: employees with salary above 50000:");
        useNativeSQL.findHighPaidEmployees().forEach(Main::printRed);
        System.out.println();

        // Print the native SQL last-name query heading.
        printRed("Native SQL: employees with last name Sharma:");
        useNativeSQL.findEmployeesByLastName().forEach(Main::printRed);
        System.out.println();

        // Print the native SQL salary-sort query heading.
        printRed("Native SQL: employees ordered by salary ascending:");
        useNativeSQL.findAllEmployeesBySalaryAscending().forEach(Main::printRed);
        System.out.println();

        // Print the native SQL salary-aggregate query heading.
        printRed("Native SQL salary total and average:");
        printRed(Arrays.toString(useNativeSQL.getSalaryTotalAndAverage()));
        System.out.println();

        // Query type: JPQL through JPA's EntityManager.createQuery().
        // Print the JPQL all-employees query heading.
        printYellow("JPQL: all employees:");
        useJPQL.findAllEmployees().forEach(Main::printYellow);
        System.out.println();

        // Print the JPQL salary-range query heading.
        printYellow("JPQL: employees with salary between 30000 and 60000:");
        useJPQL.findEmployeesBySalaryRange().forEach(Main::printYellow);
        System.out.println();

        // Print the JPQL first-name query heading.
        printYellow("JPQL: employees whose first name starts with A:");
        useJPQL.findEmployeesWhoseFirstNameStartsWithA().forEach(Main::printYellow);
        System.out.println();

        // Print the JPQL employee-count query heading.
        printYellow("JPQL employee count:");
        printYellow(useJPQL.countEmployees());
        System.out.println();

        // Print the JPQL selected-columns query heading.
        printYellow("JPQL first names and salaries:");
        useJPQL.findEmployeeFirstNamesAndSalaries()
                .forEach(row -> printYellow(Arrays.toString(row)));
        System.out.println();

        // Query type: Criteria API using CriteriaBuilder, CriteriaQuery, and Root.
        // Print the Criteria API all-employees query heading.
        printGreen("Criteria API: all employees:");
        useCriteriaAPI.findAllEmployees().forEach(Main::printGreen);
        System.out.println();

        // Print the Criteria API salary-filter query heading.
        printGreen("Criteria API: employees with salary above 50000:");
        useCriteriaAPI.findHighPaidEmployees().forEach(Main::printGreen);
        System.out.println();

        // Print the Criteria API first-name query heading.
        printGreen("Criteria API: employees named Priya:");
        useCriteriaAPI.findEmployeesNamedPriya().forEach(Main::printGreen);
        System.out.println();

        // Print the Criteria API salary-sort query heading.
        printGreen("Criteria API: employees ordered by salary descending:");
        useCriteriaAPI.findAllEmployeesBySalaryDescending().forEach(Main::printGreen);
        System.out.println();

        // Print the Criteria API average-salary query heading.
        printGreen("Criteria API average salary:");
        printGreen(useCriteriaAPI.getAverageSalary());
        System.out.println();
    }

    private static void printBlue(Object message) {
        System.out.println(ANSI_BLUE + message + ANSI_RESET);
    }

    private static void printRed(Object message) {
        System.out.println(ANSI_RED + message + ANSI_RESET);
    }

    private static void printYellow(Object message) {
        System.out.println(ANSI_YELLOW + message + ANSI_RESET);
    }

    private static void printGreen(Object message) {
        System.out.println(ANSI_GREEN + message + ANSI_RESET);
    }
}
