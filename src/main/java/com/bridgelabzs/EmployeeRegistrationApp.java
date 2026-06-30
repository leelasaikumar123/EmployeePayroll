package com.bridgelabzs;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class EmployeeRegistrationApp {
	
 public static void main(String[] a) {
	 Scanner sc=new Scanner(System.in);
	 System.out.println("----- UseCase1:Employee Registration--------");
	 try {
		ObjectOutputStream obj=new ObjectOutputStream(new FileOutputStream("employee_data.dat",true));
		System.out.println("Enter Employee ID :");
		String empId=sc.nextLine();
		Validator.validateEmpId(empId);
		System.out.println("enter name");
		String name=sc.nextLine();
		System.out.println("enter employee email");
		String email=sc.nextLine();
		Validator.validateEmail(email);
		System.out.println("enter phonenumber : ");
		String phone=sc.nextLine();
		Validator.validatePhone(phone);
		System.out.println("create username : ");
		String username=sc.nextLine();
		System.out.println("create password");
		String password=sc.nextLine();	     	    
		UserAccount account=new UserAccount(username,password);
		Employee emp=new Employee(empId, username, email, phone, account);
		obj.writeObject(emp);
		System.out.println("Employee Registration Successful");
		System.out.println("Employee ID : "+empId);
		System.out.println("Name : "+name);
		System.out.println("Email : "+email);
		System.out.println("Phone : "+phone);
		System.out.println("username : "+username);
		
		System.out.println("Data is saved in the file : employee_data.txt");
		
		System.out.println("--------TESTCASE2-----------------------");
		AuthenticationService authService = new AuthenticationService();
        Session session = authService.login();
        if (session != null) {
            System.out.println(session);
            if (session.isExpired()) {
                System.out.println("Session Expired.");
            } else {
                System.out.println("Session Active.");
            }
        } else {
            System.out.println("Login Failed.");
        }

	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (ValidationException e) {
		System.out.println(e.getMessage());
	}
 }
}
