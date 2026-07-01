package com.bridgelabzs;

public class PayrollService {
Employee employee;
String month;
SalaryComponents sc;
public PayrollService(Employee employee, String month,SalaryComponents sc) {
    this.employee=employee;
    this.month=month;
this.sc=sc;
double gross=sc.basicSalary+sc.hra+sc.da+sc.allowances;
sc.pf=sc.basicSalary*0.12;
sc.tax=gross*0.10;
sc.netPay=gross-(sc.pf+sc.tax);
    }
    
}
