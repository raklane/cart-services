package com.rakesh.cartservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for the Cart Service.
 *
 * @SpringBootApplication is a convenience annotation that combines:
 * 1. @Configuration: Marks this class as a source of bean definitions for the application context
 * 2. @EnableAutoConfiguration: Tells Spring Boot to start adding beans based on classpath settings,
 *    other beans, and various property settings. For example:
 *    - If spring-webmvc is on the classpath, this annotation flags the application as a web
 *      application and activates key behaviors like setting up a DispatcherServlet
 *    - If spring-data-jpa is found, it auto-configures JPA repositories and Hibernate
 *    - If H2 is found, it sets up an in-memory database
 * 3. @ComponentScan: Tells Spring to look for other components, configurations, and services in the
 *    com.rakesh.cartservice package, allowing it to find and register:
 *    - @Controller classes for REST endpoints
 *    - @Service classes for business logic
 *    - @Repository classes for data access
 *    - @Component classes for general Spring components
 *
 * Spring Boot Auto-Configuration Process:
 * 1. Reads spring.factories files from classpath
 * 2. Processes @Conditional annotations to determine which auto-configurations should be applied
 * 3. Creates necessary beans based on:
 *    - Application properties (application.properties/yml)
 *    - Presence of dependencies in classpath
 *    - Default configurations
 *
 * In this application, the auto-configuration:
 * - Sets up an embedded Tomcat server
 * - Configures JPA with Hibernate as the implementation
 * - Sets up H2 in-memory database
 * - Configures Spring MVC for REST endpoints
 * - Sets up JSON serialization/deserialization
 * - Enables Swagger/OpenAPI documentation
 */
@SpringBootApplication
public class CartServiceApplication {

    /**
     * Application entry point. SpringApplication.run() does the following:
     * 1. Sets up default configuration
     * 2. Starts Spring application context
     * 3. Performs class path scan
     * 4. Starts embedded Tomcat server
     * 5. Creates and initializes Spring beans
     * 6. Sets up database connection pool
     * 7. Initializes JPA repositories
     * 8. Makes the application ready to service requests
     *
     * @param args Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        SpringApplication.run(CartServiceApplication.class, args);
    }
}
