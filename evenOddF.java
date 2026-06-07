//Program to check the number is EVEN or ODD, help of FUNCTION
import java.util.*;
class evenOddF
{
	public static void function(int number)
	{
		if (number % 2 == 0)
		{
			System.out.println("Number is EVEN.");
		}
		else
		{
			System.out.println("Number is ODD.");
		}
	}
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("\nGive the No. to check EVEN or ODD: ");
		int num = sc.nextInt();
		function(num);
	}
}