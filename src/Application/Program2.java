package Application;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DepartmentDao DepartmentDao = DaoFactory.createDepartmentDao();
/*
        System.out.println("=== TEST 1: department InsertDepartment =====");
        Department newdepartment = new Department(null, "IFood");
        DepartmentDao.insert(newdepartment);
        System.out.println("Done!");
*/

        System.out.println("=== TEST 2: department findbyId =====");
        Department department = DepartmentDao.findById(3);
        System.out.println(department);


        System.out.println("\n=== TEST 3: department findAll =====");
        List<Department> list = new ArrayList<>();
        list = DepartmentDao.FindAll();
        for (Department obj : list) {
            System.out.println(obj);
        }

        System.out.println("\n=== TEST 4: department update =====");
        department = DepartmentDao.findById(1);
        department.setName("Matha Waine");
        DepartmentDao.update(department);
        System.out.println("Updated!");

        System.out.println("\n=== TEST 5: department delete =====");
        System.out.println("Enter id for delete test: ");
        int id = sc.nextInt();
        DepartmentDao.deleteById(id);
        System.out.println("Delete completed!");
    }


}

