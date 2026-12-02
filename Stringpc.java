import java.io.*;
import java.util.*;
import java.lang.String;

class Stringpc{
	public static void main(String[]args){
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the num :- ");
		/*
		System.out.println("Enter the String Which you wnat to reverse it :- ");
		
		String name = sc.nextLine();
		
	for (int i = name.length() - 1 ;i>=0 ;i--){
		System.out.print(name.charAt(i) );
	}
	System.out.println();
   */
   
   int num  = sc.nextInt();
   
   int rem ,rev = 0 ;
   int temp = num;
   
   while(num > 0){
	   rem = num % 10 ;
	   rev = rev * 10 + rem;
	   num = num/ 10;
   }
   
   System.out.println("reverse num is  :- " + rev );
   
   if (temp == rev ){
	   System.out.println(" num is palindrome :- ");
   } 
   else{
	   System.out.println("num is not palindrom");
   }
   
   
	}
}