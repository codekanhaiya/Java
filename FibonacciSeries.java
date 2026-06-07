import java.util.*;
class FibonacciSeries
{
	public static void main(String args[])
	{
		System.out.print("Enter the number: ");
		Scanner scan = new Scanner (System.in);
		int num;
		num=scan.nextInt();
		int a=0; int b=1; int i; int next;
		for(i=0; i<10; i++)
		{
			if(i<=1)
			{
				System.out.println(i);
			}
			
			else
			{
				next=a+b;
				System.out.println(next);
				a=b;
				b=next;
			}
		}
	}
}