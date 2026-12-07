package com.employee.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.employee.entity.Employee;
import com.employee.util.HibernateUtil;


public class EmployeeDAO {

    // TASK 1: Insert an Employee using persist()
  
     
    public void insertEmployee(Employee employee) {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        Transaction tx = null;

        try {

            tx = (Transaction) session.beginTransaction();

            session.persist(employee);

            tx.commit();

            System.out.println("Employee inserted successfully!");

        } catch (Exception e) {

            if (tx != null) {
                tx.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }


    // TASK 2: Fetch all Employees using HQL
    
    

    public void getAllEmployees() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {

            List<Employee> employees = session
                    .createQuery("FROM Employee", Employee.class)
                    .list();

            for (Employee emp : employees) {

                System.out.println(emp);

            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            session.close();

        }
    }


    // TASK 3: Fetch Employee by ID using session.get()

    public void getEmployeeById(int id) {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {

            Employee employee = session.get(Employee.class, id);

            if (employee != null) {

                System.out.println(employee);

            } else {

                System.out.println("Employee not found!");

            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            session.close();

        }
    }


    // TASK 4: Update salary using session.get()
 
    public void updateSalary(int id, double newSalary) {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        Transaction tx = null;

        try {

            tx = (Transaction) session.beginTransaction();

            Employee employee = session.get(Employee.class, id);

            if (employee != null) {

                employee.setSalary(newSalary);

                tx.commit();

                System.out.println("Salary updated successfully!");

            } else {

                System.out.println("Employee not found!");

                tx.rollback();

            }

        } catch (Exception e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }


    // TASK 5: Delete Employee using session.remove()

    public void deleteEmployee(int id) {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        Transaction tx = null;

        try {

            tx = (Transaction) session.beginTransaction();

            Employee employee = session.get(Employee.class, id);

            if (employee != null) {

                session.remove(employee);

                tx.commit();

                System.out.println("Employee deleted successfully!");

            } else {

                System.out.println("Employee not found!");

                tx.rollback();

            }

        } catch (Exception e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }


    // TASK 6: Insert 10 Employees using a single transaction

    public void insertTenEmployees() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        Transaction tx = null;

        try {

            tx = (Transaction) session.beginTransaction();

            for (int i = 1; i <= 10; i++) {

                Employee employee = new Employee(
                        "Employee" + i,
                        "IT",
                        30000 + (i * 1000)
                );

                session.persist(employee);

            }

            tx.commit();

            System.out.println("10 Employees inserted successfully!");

        } catch (Exception e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }


    // TASK 7: Update department using session.update()

    public void updateDepartment(int id, String newDepartment) {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        Transaction tx = null;

        try {

            // Fetch Employee using first Session
            Employee employee = session.get(Employee.class, id);

            if (employee == null) {

                System.out.println("Employee not found!");

                return;

            }

            // Close first Session
            // Employee becomes detached
            session.close();

            // Modify detached Employee
            employee.setDepartment(newDepartment);

            // Open a new Session
            session = HibernateUtil
                    .getSessionFactory().openSession();

            tx = (Transaction) session.beginTransaction();

            // Reattach detached Employee
            session.update(employee);

            tx.commit();

            System.out.println("Department updated successfully!");

        } catch (Exception e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();

        } finally {

            if (session.isOpen()) {
                session.close();
            }

        }
    }


    // TASK 8: Delete all HR Employees using HQL

    public void deleteHREmployees() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        Transaction tx = null;

        try {

            tx = session.beginTransaction();

            String hql = "DELETE FROM Employee e "
                       + "WHERE e.department = :dept";

            int deletedCount = session
                    .createQuery(hql)
                    .setParameter("dept", "HR")
                    .executeUpdate();

            tx.commit();

            System.out.println(
                    deletedCount + " HR employees deleted."
            );

        } catch (Exception e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }
    
    
    // Section 2: Native SQL Queries
 // Task 9: Fetch all employees whose salary is greater than 50,000.
  
    // TASK 9: Fetch employees whose salary is greater than 50000

    public List<Employee> getEmployeesSalaryAbove50000() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String sql = "SELECT * FROM employee WHERE salary > 50000";

            List<Employee> employees = session
                    .createNativeQuery(sql, Employee.class)
                    .getResultList();

            return employees;

        } finally {
            session.close();
        }
    }

    // TASK 10: Fetch employees in descending order of salary

    public List<Employee> getEmployeesBySalaryDescending() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String sql = "SELECT * FROM employee ORDER BY salary DESC";

            List<Employee> employees = session
                    .createNativeQuery(sql, Employee.class)
                    .getResultList();

            return employees;

        } finally {
            session.close();
        }
    }

    // TASK 11: Find the highest salary among all employees

    public Double getHighestSalary() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String sql = "SELECT MAX(salary) FROM employee";

            Number result = (Number) session
                    .createNativeQuery(sql)
                    .uniqueResult();

            return result == null ? null : result.doubleValue();

        } finally {
            session.close();
        }
    }

    // TASK 12: Calculate the total salary of all employees

    public Double getTotalSalary() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String sql = "SELECT SUM(salary) FROM employee";

            Number result = (Number) session
                    .createNativeQuery(sql)
                    .uniqueResult();

            return result == null ? null : result.doubleValue();

        } finally {
            session.close();
        }
    }

    // TASK 13: Display department-wise employee count

    public void getDepartmentWiseEmployeeCount() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String sql = "SELECT department, COUNT(*) "
                       + "FROM employee "
                       + "GROUP BY department";

            List<Object[]> results = session
                    .createNativeQuery(sql)
                    .getResultList();

            for (Object[] row : results) {

                String department = (String) row[0];

                Number count = (Number) row[1];

                System.out.println(
                        "Department: " + department
                        + ", Employee Count: " + count
                );
            }

        } finally {
            session.close();
        }
    }

    // TASK 14: Fetch employees whose salary is between 40000 and 80000

    public List<Employee> getEmployeesBySalaryRange() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String sql = "SELECT * FROM employee "
                       + "WHERE salary BETWEEN 40000 AND 80000";

            List<Employee> employees = session
                    .createNativeQuery(sql, Employee.class)
                    .getResultList();

            return employees;

        } finally {
            session.close();
        }
    }
    
    

    // SECTION 3: HQL QUERIES

    // TASK 15: Fetch employees whose names start with 'A'

    public List<Employee> getEmployeesStartingWithA() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String hql = "FROM Employee e WHERE e.name LIKE :pattern";

            List<Employee> employees = session
                    .createQuery(hql, Employee.class)
                    .setParameter("pattern", "A%")
                    .getResultList();

            return employees;

        } finally {
            session.close();
        }
    }


    // TASK 16: Fetch employees whose salary is greater than average salary

    public List<Employee> getEmployeesAboveAverageSalary() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String hql = "FROM Employee e "
                       + "WHERE e.salary > "
                       + "(SELECT AVG(e2.salary) FROM Employee e2)";

            List<Employee> employees = session
                    .createQuery(hql, Employee.class)
                    .getResultList();

            return employees;

        } finally {
            session.close();
        }
    }


    // TASK 17: Find the second-highest salary using HQL

    public Double getSecondHighestSalary() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String hql = "SELECT DISTINCT e.salary "
                       + "FROM Employee e "
                       + "ORDER BY e.salary DESC";

            List<Double> salaries = session
                    .createQuery(hql, Double.class)
                    .setFirstResult(1)
                    .setMaxResults(1)
                    .getResultList();

            return salaries.isEmpty() ? null : salaries.get(0);

        } finally {
            session.close();
        }
    }


    // TASK 18: Fetch employees belonging to IT, HR and Finance departments

    public List<Employee> getEmployeesByDepartments() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String hql = "FROM Employee e "
                       + "WHERE e.department IN (:departments)";

            List<Employee> employees = session
                    .createQuery(hql, Employee.class)
                    .setParameterList(
                            "departments",
                            List.of("IT", "HR", "Finance")
                    )
                    .getResultList();

            return employees;

        } finally {
            session.close();
        }
    }


    // TASK 19: Display department-wise average salary using GROUP BY

    public void getDepartmentWiseAverageSalary() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        try {
            String hql = "SELECT e.department, AVG(e.salary) "
                       + "FROM Employee e "
                       + "GROUP BY e.department";

            List<Object[]> results = session
                    .createQuery(hql)
                    .getResultList();

            for (Object[] row : results) {

                String department = (String) row[0];

                Double averageSalary = ((Number) row[1]).doubleValue();

                System.out.println(
                        "Department: " + department
                        + ", Average Salary: " + averageSalary
                );
            }

        } finally {
            session.close();
        }
    }


    // TASK 20: Increase salary of all IT employees by 10% using HQL bulk UPDATE

    public void increaseITEmployeesSalary() {

        Session session = HibernateUtil
                .getSessionFactory().openSession();

        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            String hql = "UPDATE Employee e "
                       + "SET e.salary = e.salary * 1.10 "
                       + "WHERE e.department = :dept";

            int updatedCount = session
                    .createQuery(hql)
                    .setParameter("dept", "IT")
                    .executeUpdate();

            tx.commit();

            System.out.println(
                    updatedCount + " IT employees' salaries increased by 10%."
            );

        } catch (Exception e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            e.printStackTrace();

        } finally {
            session.close();
        }
    }


}


