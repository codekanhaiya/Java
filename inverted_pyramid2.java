import java.util.*;
class inverted_pyramid2
{
  public static void main(String args[])
  {
	  int m=5,n=5;
	 for(int i=1;i<=n;i++)
	{
		for(int j=1; j<=m-i; j++)
		{
			System.out.print(" ");
		}
		for(int j=1;j<=i;j++)
		{
			System.out.print("*");
		}
		System.out.println();
	}		
  }
}