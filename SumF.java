// This program is written to find the Sum with the help of FUNCTION
import java.util.*;
class SumF{
	 public static int addition(int a,int b){
		 return(a+b);
	 }
	 
	 public static void multiply(int a, int b){
	    System.out.println("Multiply = "+(a*b));
	 }
	 
	 public static void main(String args[]){
	 System.out.println("Give two numbers:");
	 Scanner sc = new Scanner(System.in);
	 int a = sc.nextInt();
	 int b = sc.nextInt();
	 int sum = addition(a,b);
	 System.out.println("Sum = "+sum);
	 multiply(a,b);
	 }
}