package com.bridgelabzs;

import java.util.Scanner;

public class Usecase6 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try {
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
    System.out.println("Create Password : ");
    String password=sc.nextLine();
    System.out.println("ALL inputs were  valid,Registration/Login proceed");
        } catch (ValidationException e) {
           System.out.println("Validation Exception");
           System.out.println(e.getMessage());
        }
    }
}
