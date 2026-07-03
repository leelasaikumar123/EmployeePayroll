package com.bridgelabzs;

import java.util.ArrayList;
import java.util.Iterator;

public class ManagerDashBoard implements Dashboard {

	@Override
	public void display(ArrayList payslips, Employee employee) {
		System.out.println("=============================MANAGER DASHBOARD===============================");
		System.out.println("Manager : "+employee.getName());
		System.out.println("DASH BOARD TYPE : "+this.getClass().getName());
		double total=0;
		Iterator it2=payslips.iterator();
		while(it2.hasNext()) {
			PaySlipClass ps=(PaySlipClass)it2.next();
			total=total+ps.getNetPay();
		}
		
		System.out.println("Yearly Earnings : "+total);

	}

}
