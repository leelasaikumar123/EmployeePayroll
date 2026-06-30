package com.bridgelabzs;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AuthenticationService{
 private Map<String,User> users=new HashMap<>();
 private int maxAttempts=3;
 public AuthenticationService(){
    users.put("emp1",new RegularEmployee("emp1", "Emp@1234"));
    users.put("manager1",new Manager("manager1", "Mng@1234"));
 }

 public Session login(){
            Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= maxAttempts; i++) {
            System.out.print("Enter Username: ");
            String username = sc.nextLine();
            System.out.print("Enter Password: ");
            String password = sc.nextLine();
            User user = users.get(username);
            if (user != null && user.authenticate(username, password)) {
                System.out.println("\nLogin Successful!");
                System.out.println("Role: " + user.getRole());
                showDashboard(user.getRole());
                return new Session(username);
            } else {
                System.out.println("Invalid Username or Password");
                System.out.println("Attempts Left : " + (maxAttempts - i));
            }
        }

        System.out.println("Maximum Login Attempts Reached.");
        return null; 
 }
 private void showDashboard(String role){
        System.out.println("\n====== DASHBOARD ======");
        if (role.equals("EMPLOYEE")) {
            System.out.println("Employee Dashboard");
            System.out.println("View Payslip | Update Profile");
        } else {
            System.out.println("Manager Dashboard");
            System.out.println("Approve Leave | Generate Reports");
 }
}
}