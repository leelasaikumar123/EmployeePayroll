package com.bridgelabzs;

public class RegularEmployee extends User {

    public RegularEmployee(String username,String password) {
    super(username,password,"EMPLOYEE");
    
    }
    @Override
    public boolean authenticate(String username,String password){
      return this.username.equals(username) && PasswordUtil.verify(password, passwordHASH);
    }
}
