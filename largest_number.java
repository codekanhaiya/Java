//Print the largest number of given 5 numbers using ladder if-else statements.
import java.util.*;
class largest_number{
	public static void main(String[] args)
	{
		int a[]=new int[5];
		Scanner scan = new Scanner(System.in);
		System.out.println("Give the five numbers: ");
		for(int i=0;i<=4;i++)
		{
			a[i] = scan.nextInt();
		}
		int greatest = a[0], lowest = a[0];
		for(int i=1; i<=4; i++)
		{
			if(a[i]>greatest)
				greatest=a[i];
			if(a[i]<lowest)
				lowest=a[i];
		}
		System.out.println("Largest No.: "+greatest);
		System.out.println("Lowest No.: "+lowest);
	}
}