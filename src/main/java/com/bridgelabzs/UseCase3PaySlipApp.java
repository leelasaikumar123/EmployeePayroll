package com.bridgelabzs;

import java.util.Scanner;

public class UseCase3PaySlipApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("==============================USECASE3========================================");
        System.out.println("Enter Employee ID :");
		String empId=sc.nextLine();
		System.out.println("enter name");
		String name=sc.nextLine();
        Employee emp=new Employee(empId, name);
      System.out.println("Enter month eg (January 2026)");
      String month=sc.nextLine();
      System.out.println("Enter Basic Salary :");
      double basic=sc.nextDouble();
      System.out.println("Enter HRA : ");
      double hra=sc.nextDouble();
      System.out.println("Enter DA : ");
      double da=sc.nextDouble();
      System.out.println("Enter Allowances : ");
      double allowances=sc.nextDouble();
     SalaryComponents components=new SalaryComponents(basic, hra, da, allowances);
    PayrollService service=new PayrollService(emp,month,components);
    Payslip payslip=new Payslip(emp, components, month);
    System.out.println(payslip.toString());
    }
}
