import java.io.*;
import java.util.*;
import java.lang.String;

class palindrome{
	public static void main(String[]args){
		int rem,rev=0 ,num;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String:- ");
		num =  sc.nextInt();
		
		int temp = num;
		
		while(num >0 ){
		  rem = num % 10 ;
		  rev = rev * 10 + rem  ;
		  num = num /10;
		}
		System.out.println("the rev num is "+ rev);
		
		if(temp == rev ){
			System.out.println("The num is palindrome");
		}
		else{
			System.out.println("the num is not palindrome:- ");
		}
		}
}
