package com.cts.persistence;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.cts.entity.Employee;

import jakarta.annotation.PreDestroy;

@Component
public class HibernateUtil {

    private final StandardServiceRegistry registry;
    private final SessionFactory sessionFactory;

    public HibernateUtil(Environment environment) {
        Properties settings = new Properties();
        settings.put("hibernate.connection.driver_class",
                environment.getProperty("spring.datasource.driver-class-name", "com.mysql.cj.jdbc.Driver"));
        settings.put("hibernate.connection.url", environment.getRequiredProperty("spring.datasource.url"));
        settings.put("hibernate.connection.username", environment.getRequiredProperty("spring.datasource.username"));
        settings.put("hibernate.connection.password", environment.getRequiredProperty("spring.datasource.password"));
        settings.put("hibernate.dialect", environment.getProperty(
                "spring.jpa.database-platform", "org.hibernate.dialect.MySQLDialect"));
        settings.put("hibernate.hbm2ddl.auto", environment.getProperty("spring.jpa.hibernate.ddl-auto", "update"));
        settings.put("hibernate.show_sql", environment.getProperty("spring.jpa.show-sql", "true"));

        StandardServiceRegistry builtRegistry = new StandardServiceRegistryBuilder()
                .applySettings(settings)
                .build();
        try {
            this.sessionFactory = new MetadataSources(builtRegistry)
                    .addAnnotatedClass(Employee.class)
                    .buildMetadata()
                    .buildSessionFactory();
            this.registry = builtRegistry;
        } catch (RuntimeException exception) {
            StandardServiceRegistryBuilder.destroy(builtRegistry);
            throw new IllegalStateException("Could not initialize Hibernate", exception);
        }
    }

    public SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    @PreDestroy
    public void shutdown() {
        if (sessionFactory.isOpen()) {
            sessionFactory.close();
        }
        StandardServiceRegistryBuilder.destroy(registry);
    }
}
