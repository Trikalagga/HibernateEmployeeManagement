package com.employee;

import java.util.List;


import com.employee.dao.EmployeeDAO;
import com.employee.entity.Employee;
import com.employee.util.HibernateUtil;


public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // Task 1: Insert Employee
        Employee emp = new Employee(
                "Rahul",
                "IT",
                45000
        );

        dao.insertEmployee(emp);


        // Task 2: Fetch All Employees
        dao.getAllEmployees();


        // Task 3: Fetch Employee by ID
        dao.getEmployeeById(1);
//
//
//        // Task 4: Update Salary
//        dao.updateSalary(1, 60000);
//
//
//        // Task 5: Delete Employee
//        // dao.deleteEmployee(2);
//
//
//        // Task 6: Insert 10 Employees
//        // dao.insertTenEmployees();
//
//
//        // Task 7: Update Department
//        // dao.updateDepartment(1, "HR");
//
//
//        // Task 8: Delete HR Employees
//        // dao.deleteHREmployees();
//
//
//
//        // TASK 9: Salary greater than 50000
//        System.out.println("\nTASK 9: Employees with salary above 50000");
//
//        List<Employee> task9 = dao.getEmployeesSalaryAbove50000();
//        task9.forEach(System.out::println);
//
//
//        // TASK 10: Employees in descending order of salary
//        System.out.println("\nTASK 10: Employees by descending salary");
//
//        List<Employee> task10 = dao.getEmployeesBySalaryDescending();
//        task10.forEach(System.out::println);
//
//
//        // TASK 11: Highest salary
//        System.out.println("\nTASK 11: Highest salary");
//
//        System.out.println(dao.getHighestSalary());
//
//
//        // TASK 12: Total salary
//        System.out.println("\nTASK 12: Total salary");
//
//        System.out.println(dao.getTotalSalary());
//
//
//        // TASK 13: Department-wise employee count
//        System.out.println("\nTASK 13: Department-wise employee count");
//
//        dao.getDepartmentWiseEmployeeCount();
//
//
//        // TASK 14: Salary between 40000 and 80000
//        System.out.println("\nTASK 14: Employees with salary between 40000 and 80000");
//
//        List<Employee> task14 = dao.getEmployeesBySalaryRange();
//        task14.forEach(System.out::println);
//
//
//        // TASK 15: Names starting with A
//        System.out.println("\nTASK 15: Employees whose names start with A");
//
//        dao.getEmployeesStartingWithA()
//                .forEach(System.out::println);
//
//
//        // TASK 16: Salary greater than average salary
//        System.out.println("\nTASK 16: Employees above average salary");
//
//        dao.getEmployeesAboveAverageSalary()
//                .forEach(System.out::println);
//
//
//        // TASK 17: Second-highest salary
//        System.out.println("\nTASK 17: Second-highest salary");
//
//        System.out.println(dao.getSecondHighestSalary());
//
//
//        // TASK 18: Employees in IT, HR and Finance
//        System.out.println("\nTASK 18: Employees in IT, HR and Finance");
//
//        dao.getEmployeesByDepartments()
//                .forEach(System.out::println);
//
//
//        // TASK 19: Department-wise average salary
//        System.out.println("\nTASK 19: Department-wise average salary");
//
//        dao.getDepartmentWiseAverageSalary();
//
//
//        // TASK 20: Increase IT employees' salary by 10%
//        System.out.println("\nTASK 20: Increase IT employees' salary by 10%");
//
//        dao.increaseITEmployeesSalary();

     

        // Close SessionFactory
        HibernateUtil.getSessionFactory().close();

    }
}