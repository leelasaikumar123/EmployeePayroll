package com.bridgelabzs;

public final class PaySlipClass implements Cloneable {

    private final String empId;
    private final String empName;
    private final String month;
    private final double netPay;
    public PaySlipClass(String empId, String empName, String month, double netPay) {
        this.empId = empId;
        this.empName = empName;
        this.month = month;
        this.netPay = netPay;
    }
    
   public Object clone(){
    return new PaySlipClass(empId, empName, month, netPay);
   }
   public boolean equals(Object o){
if(o==null){
    return false;
}
PaySlipClass c1=(PaySlipClass)o;
return c1.empId.equals(empId) && c1.empName.equals(empName) && c1.month.equals(month) && c1.netPay==netPay;
   }

   public int hashcode(){
    int result=17;
    result =31*result+empId.hashCode();
    result=31*result+month.hashCode();
    return result;
   }

   public String toString(){
    return "PAYSLIP\n"
    +"Employee ID : "+empId+"\n"
    +"Employee Name : "+empName +"\n"
    +"Month : "+month+"\n"
    +"Net Pay"+netPay+"\n"
    ;
   }

   public String getEmpId() {
    return empId;
   }

   public String getEmpName() {
    return empName;
   }

   public String getMonth() {
    return month;
   }

   public double getNetPay() {
    return netPay;
   }
public String monthAndSalary(){
	return month+" : "+netPay;
}
}
