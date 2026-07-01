    package com.bridgelabzs;

public class Session{
private String username;
private long loginTime;
private long timeoutmillis=300000;
public Session(String username) {
    this.username = username;
}
public boolean isExpired(){
return (System.currentTimeMillis() - loginTime) > timeoutmillis;
}

public String toString(){
    return "Session active for user : "+username;
}
}