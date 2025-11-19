/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.techeiplannetspringboot.techeiplannetspringboot;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

/**
 *
 * @author godwin
 */
@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class StudentControllerTest {
    
    @Container
    public static PostgreSQLContainer<?> postgres = new
    PostgreSQLContainer<>("postgres:15")
    .withDatabaseName("scores")
    .withUsername("postgres")
    .withPassword("example");
    
    
    @Test
    void contextLoads() {
    // a simple smoke test to ensure Spring context starts with Testcontainers backing DB
    }

}
