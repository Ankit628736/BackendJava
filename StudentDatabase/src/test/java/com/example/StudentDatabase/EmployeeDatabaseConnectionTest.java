package com.example.StudentDatabase;
import com.example.StudentDatabase.repository.EmployeeRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class EmployeeDatabaseConnectionTest {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Test
    void testDatabaseConnection() {

        long count = employeeRepository.count();

        System.out.println("Database connected successfully!");
        System.out.println("Total Employees: " + count);

        assertTrue(count >= 0);
    }
}
