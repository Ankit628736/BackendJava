
package com.example.StudentDatabase;

import com.example.StudentDatabase.entity.Employee;
import com.example.StudentDatabase.service.EmployeeService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class EmployeeServiceTest {

    @Autowired
    private EmployeeService employeeService;

    @Test
    void testGetAllEmployees() {

        List<Employee> employees = employeeService.getAllEmployees();

        assertNotNull(employees);

        System.out.println("Total Employees: " + employees.size());
    }

    @Test
    void testSaveEmployee() {

        Employee employee = new Employee();

        employee.setName("JUnit Test");
        employee.setEmail("junit2.test@example.com");
        employee.setDepartment("Testing");
        employee.setSalary(new BigDecimal("45000"));

        Employee saved = employeeService.saveEmployee(employee);

        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("JUnit Test", saved.getName());

        System.out.println("Employee saved successfully!");
    }
    @Test
    void testGetEmployeeById() {

        // First, create an employee
        Employee employee = new Employee();

        employee.setName("Rahul");
        employee.setEmail("rahul.test@example.com");
        employee.setDepartment("Java");
        employee.setSalary(new BigDecimal("50000"));

        Employee saved = employeeService.saveEmployee(employee);

        // Now fetch employee using generated ID
        var result = employeeService.getEmployeeById(saved.getId());

        // Verify result
        assertTrue(result.isPresent());
        assertEquals(saved.getId(), result.get().getId());
        assertEquals("Rahul", result.get().getName());

        System.out.println("Employee found: " + result.get().getName());
    }
    @Test
    void testGetEmployeeByIdNotFound() {

        var result = employeeService.getEmployeeById(-1L);

        assertTrue(result.isEmpty());

        System.out.println("Employee not found!");
    }
    @Test
    void testUpdateEmployee() {

        // Create employee
        Employee employee = new Employee();

        employee.setName("Rahul");
        employee.setEmail("rahul.update@example.com");
        employee.setDepartment("Java");
        employee.setSalary(new BigDecimal("40000"));

        Employee saved = employeeService.saveEmployee(employee);

        // Update employee
        Employee updated = new Employee();

        updated.setName("Rahul Kumar");
        updated.setEmail("rahul.update@example.com");
        updated.setDepartment("Spring Boot");
        updated.setSalary(new BigDecimal("60000"));

        Employee result =
                employeeService.updateEmployee(saved.getId(), updated);

        // Verify updated values
        assertEquals("Rahul Kumar", result.getName());
        assertEquals("Spring Boot", result.getDepartment());
        assertEquals(new BigDecimal("60000"), result.getSalary());

        System.out.println("Employee updated successfully!");
    }
    @Test
    void testDeleteEmployee() {

        // Create employee
        Employee employee = new Employee();

        employee.setName("Delete Test");
        employee.setEmail("delete.test@example.com");
        employee.setDepartment("Testing");
        employee.setSalary(new BigDecimal("30000"));

        Employee saved = employeeService.saveEmployee(employee);

        // Delete employee
        employeeService.deleteEmployee(saved.getId());

        // Verify employee is deleted
        var result = employeeService.getEmployeeById(saved.getId());

        assertTrue(result.isEmpty());

        System.out.println("Employee deleted successfully!");
    }
    @Test
    void testUpdateEmployeeNotFound() {

        Employee employee = new Employee();

        employee.setName("Test");
        employee.setEmail("test.notfound@example.com");
        employee.setDepartment("Testing");
        employee.setSalary(new BigDecimal("30000"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> employeeService.updateEmployee(-1L, employee)
        );

        assertEquals("Employee not found", exception.getMessage());

        System.out.println("Update not found test passed!");
    }
}
