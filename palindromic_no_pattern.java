import java.util.*;
class palindromic_no_pattern
{
public static void main(String args[])
{
	int m=8;
	for(int i=1;i<=m;i++)
	{
		for(int j=m-i;j>0;j--)
		{
		System.out.print(" ");
		}
		for(int j=i;j>=1;j--)
		{
			System.out.print(j);
		}
		for(int j=2;j<=i;j++)
		{
			System.out.print(j);
		}
		System.out.println();
	}
	
}
}