// This program is written to check number is PALINDROME or not with the help of FUNCTION
import java.util.*;
class palindrome{
	public static void palindrome(int a)
	{
		int c=0,e,b = a;
		while(b != 0)
		{
			e = b%10;
			c = c*10+e;
			b = b/10;
		}
		if (a==c)
		{
			System.out.println("Number is PALINDROME.");
		}
		else
		{
			System.out.println("Number is not PALINDROME.");
		}
	}
	
	public static void main(String args[])
	{
		System.out.println("Give the number: ");
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		palindrome(a);
	}
}
