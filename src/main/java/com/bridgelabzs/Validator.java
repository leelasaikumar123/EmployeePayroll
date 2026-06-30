package com.bridgelabzs;

public class Validator {

	public static void validateEmail(String email) throws ValidationException {
		if(email.matches("[a-zA-Z0-9_+%-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
			return;
		}
		else {
			throw new ValidationException("Invalid email Entered");
		}
	}
	
	public static void validatePhone(String phone) throws ValidationException {
		if(phone.matches("^[6789]{1}[0-9]{9}$")) {
			return;
		}
		else {
			throw new ValidationException("Invalid mobile number Entered");
		}
	}
	
	public static void validateEmpId(String empId) throws ValidationException {
		if(empId.matches("EMP-[0-9]{4}")) {
			return;
		}
		else {
			throw new ValidationException("Invalid employee id Entered");
		}
	}
}
