package model.application;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.entities.Department;

import java.util.List;
import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        DepartmentDao departmentDao = DaoFactory.createDepartmentDao();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== TEST 1: Department findById ====");
        Department department = departmentDao.findById(3);
        System.out.println(department);

        System.out.println("\n=== TEST 2: Department findAll ====");
        List<Department> list = departmentDao.findAll();
        for (Department obj : list) {
            System.out.println(obj);
        }

        System.out.println("\n=== TEST 3: department insert =====");
        department = new Department (null, "Food");
        departmentDao.insert(department);
        System.out.println("Inserted! New ID = " + department.getId());

        System.out.println("\n=== TEST 4: department update =====");
        department = departmentDao.findById(1);
        department.setName("Marketing");
        departmentDao.update(department);

        System.out.println("\n=== TEST 5: department delete =====");
        System.out.println("Enter id for the delete test: ");
        int id = sc.nextInt();
        departmentDao.deleteById(id);
        System.out.println("Delete completed");
    }
}
