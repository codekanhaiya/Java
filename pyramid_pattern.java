import java.util.*;
class pyramid_pattern
{
public static void main(String args[])
{
	int m=6;
	for(int i=1;i<=m;i++)
	{
		for(int j=1;j<=i;j++)
		{
			System.out.print(" ");
		}
		for(int j=m;j>=i;j--)
		{
			System.out.print("@ ");
		}
		System.out.println();
	}
}
}