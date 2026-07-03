package com.bridgelabzs;

class Main {
    public static void main(String[] args) {
      C c=new C();
      c.print();
      
    }
}
interface A{
    void print();
}
abstract class B implements A{
@Override
public void print() {
	System.out.println("Printing");
	
}    
}
class C extends B{
	
}