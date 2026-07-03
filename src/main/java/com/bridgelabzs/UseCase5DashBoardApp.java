package com.bridgelabzs;

import java.util.ArrayList;
import java.util.Scanner;

public class UseCase5DashBoardApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("==================================USECASE5======================================");
		System.out.println("enter Employee ID : ");
		String empId=sc.nextLine();
		System.out.println("Enter Employee Name : ");
		String name=sc.nextLine();
		System.out.println("Enter Role EMPLOYEE/MANAGER");
		String role=sc.nextLine();
		Employee emp=new Employee(empId, name);
		ArrayList<PaySlipClass> paySlips = new ArrayList<>();
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "January", 45000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "February", 46000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "March", 47000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "April", 48000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "May", 49000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "June", 50000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "July", 51000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "August", 52000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "September", 53000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "October", 54000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "November", 55000));
		paySlips.add(new PaySlipClass("EMP-1001", "Sai Babu", "December", 56000));
 
		Dashboard ds=DashBoardFactory.getDashboard(role);
		ds.display(paySlips, emp);
	}

}
