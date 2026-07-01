package com.bridgelabzs;

import java.io.Serializable;

public class Employee implements Serializable {
private String empId;
private String name;
private String email;
private String phone;
private UserAccount account;

public Employee(String empId, String name) {
	this.empId = empId;
	this.name = name;
}
public Employee(String empId, String name, String email, String phone, UserAccount account) {
	super();
	this.empId = empId;
	this.name = name;
	this.email = email;
	this.phone = phone;
	this.account = account;
}
public String getEmpId() {
	return empId;
}
public void setEmpId(String empId) {
	this.empId = empId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}
public UserAccount getAccount() {
	return account;
}
public void setAccount(UserAccount account) {
	this.account = account;
}
@Override
public String toString() {
	return "Employee [empId=" + empId + ", name=" + name + ", email=" + email + ", phone=" + phone + ", account="
			+ account + "]";
}

}
