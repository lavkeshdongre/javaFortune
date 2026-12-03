import java.io.*;
import java.util.*;
import java.lang.*;

class capsule{
	
     private String name;
	 private int age;
	 
	 public void setname(String name){
		 this.name= name;
	 }
	 
	 public void setage(int age){
		 this.age= age;
	 }
	 
	 public String getname(){
		 return name;
	 }
	 
	 public int getage(){
		 return age;
	 }
}

public class encapsulation{
	public static void main(String[]args){
		capsule c = new capsule();
		
		c.setname("lavkesh");
		c.setage(22);
		
		System.out.println("my name is :- " + c.getname());
		System.out.println("my age is :- " + c.getage());
		
	}
}