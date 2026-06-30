package com.bridgelabzs;

public class Manager extends User {

    public Manager(String username,String password) {
    super(username,password,"MANAGER");
    
    }
    @Override
    public boolean authenticate(String username,String password){
   return this.username.equals(username) && PasswordUtil.verify(password, passwordHASH);
    }
}
