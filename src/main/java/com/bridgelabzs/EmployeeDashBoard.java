package com.bridgelabzs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class EmployeeDashBoard implements Dashboard{

	@Override
	public void display(ArrayList paylips, Employee employee) {
		System.out.println("==========Employee DashBoard=============");
		System.out.println("welcome,"+employee.getName());
		
		System.out.println("DashBoard Type : "+this.getClass().getName());
		
		Collections.sort(paylips,new Comparator<Object>() {

			@Override
			public int compare(Object o1, Object o2) {
			PaySlipClass p1=(PaySlipClass)o1;
			PaySlipClass p2=(PaySlipClass)o2;
			return (int)(p2.getNetPay()-p1.getNetPay());
			}
		});
		
		System.out.println("Displaying top 3 payslips");
		paylips.stream().limit(3).forEach(obj->{
			 PaySlipClass ps = (PaySlipClass) obj;
	           System.out.println(ps.monthAndSalary());
		});
		
		double total=0;
		Iterator it2=paylips.iterator();
		while(it2.hasNext()) {
			PaySlipClass ps=(PaySlipClass)it2.next();
			total=total+ps.getNetPay();
		}
		
		System.out.println("Yearly Earnings : "+total);
	}

}
