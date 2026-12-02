import java.io.*;
import java.util.*;
import java.lang.String;

class fibonaci{
	public static void main(String[]args){
		int a =0 ,b= 1,c;
		Scanner sc = new Scanner(System.in);
		System.out.println("Eneter the number :- ");
		int n = sc.nextInt();
		
		 
	    for(int i = 0; i <= n; i++){
				System.out.println("the series is "+ a);

		
			c = a+b;
			a = b;
			b = c;;
			
			
	}
	
	}
	
}