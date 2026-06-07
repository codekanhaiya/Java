// This program is written to find the FACTORIAL with the help of FUNCTION
import java.util.*;
class FactorialClass
{
	 public static void main(String args[])
	 {
		System.out.println("Give the number to find factorial:");
		Scanner sc = new Scanner(System.in);
		int f = sc.nextInt();
		if(f<0)
			{System.out.println("Not Defined");}
		else{
			int x = fact(f);
			System.out.println("Factorial = "+ x);
			}
	 }
	 
	 public static int fact(int a)
	 {
		if(a!=0)
			return a*fact(a-1);
		else
			return 1;
	 }
}