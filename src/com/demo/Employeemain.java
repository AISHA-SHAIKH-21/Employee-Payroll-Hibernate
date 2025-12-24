package com.demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Employeemain {

    static SessionFactory factory;

    public static void main(String[] args) {

        factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EMPLOYEE PAYROLL SYSTEM =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Update Salary");
            System.out.println("3. Delete Employee");
            System.out.println("4. View Employee & Payslip");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    insertEmployee(sc);
                    break;

                case 2:
                    updateEmployee(sc);
                    break;

                case 3:
                    deleteEmployee(sc);
                    break;

                case 4:
                    viewPayslip(sc);
                    break;

                case 5:
                    factory.close();
                    sc.close();
                    System.out.println("Application Closed.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- INSERT ----------------
    public static void insertEmployee(Scanner sc) {

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Employee e = new Employee();

        System.out.print("Enter Employee ID: ");
        e.setEid(sc.nextInt());

        sc.nextLine();
        System.out.print("Enter Name: ");
        e.setEname(sc.nextLine());

        System.out.print("Enter Basic Salary: ");
        e.setEsal(sc.nextDouble());

        session.save(e);
        tx.commit();
        session.close();

        System.out.println("\nEmployee Inserted Successfully!");
        generatePayslip(e);
    }

    // ---------------- UPDATE ----------------
    public static void updateEmployee(Scanner sc) {

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID to Update: ");
        int id = sc.nextInt();

        Employee e = session.get(Employee.class, id);

        if (e != null) {
            System.out.print("Enter New Salary: ");
            e.setEsal(sc.nextDouble());

            session.update(e);
            tx.commit();
            System.out.println("Salary Updated Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }

        session.close();
    }

    // ---------------- DELETE ----------------
    public static void deleteEmployee(Scanner sc) {

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();

        Employee e = session.get(Employee.class, id);

        if (e != null) {
            session.delete(e);
            tx.commit();
            System.out.println("Employee Deleted Successfully!");
        } else {
            System.out.println("Employee Not Found!");
        }

        session.close();
    }

    // ---------------- VIEW + PAYSLIP ----------------
    public static void viewPayslip(Scanner sc) {

        Session session = factory.openSession();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee e = session.get(Employee.class, id);

        if (e != null) {
            generatePayslip(e);
        } else {
            System.out.println("Employee Not Found!");
        }

        session.close();
    }

    // ---------------- PAYSLIP ----------------
    public static void generatePayslip(Employee e) {

        double basic = e.getEsal();
        double hra = basic * 0.20;
        double da = basic * 0.10;
        double pf = basic * 0.12;
        double gross = basic + hra + da;
        double tax = gross * 0.05;
        double net = gross - (pf + tax);

        System.out.println("\n----------- PAY SLIP -----------");
        System.out.println("Employee ID   : " + e.getEid());
        System.out.println("Employee Name : " + e.getEname());
        System.out.println("--------------------------------");
        System.out.println("Basic Salary  : " + basic);
        System.out.println("HRA (20%)     : " + hra);
        System.out.println("DA (10%)      : " + da);
        System.out.println("PF (12%)      : " + pf);
        System.out.println("Tax (5%)      : " + tax);
        System.out.println("--------------------------------");
        System.out.println("Net Salary    : " + net);
        System.out.println("--------------------------------");
    }
}

