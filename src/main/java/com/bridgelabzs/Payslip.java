package com.bridgelabzs;

public class Payslip {
    private Employee employee;
    private SalaryComponents components;
    private String month;
    public Payslip(Employee employee, SalaryComponents components, String month) {
        this.employee = employee;
        this.components = components;
        this.month = month;
    }
    @Override
    public String toString() {
        return "/n=========PAYSLIP==========/n"+"\n"
        +"Month :"+month+"\n"
        +"Employee ID : "+employee.getEmpId()+"\n"
        +"Employee Name : "+employee.getName()+"\n"
        +"------Earnings-------"+"\n"+"\n"
        +"Basic Salary : "+components.basicSalary +"\n"
        +"HRA : "+components.hra +"\n"
        +"DA :"+components.da+"\n"
        +"Allowances : "+components.allowances +"\n"+"\n"
        +"-----DEDUCTIONS-----------"+"\n"+"\n"
        +"PF : "+components.pf+"\n"
        +"TAX : "+components.tax+"\n"
        +"Net Pay"+components.netPay+"\n"
        +"===================================================="+"\n";

    }
    
}
