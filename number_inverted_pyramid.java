import java.util.*;
class number_inverted_pyramid
{
 public static void main(String args[])
 {
	 int m=5;
	 for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=m-i+1;j++)
			{
				System.out.print(j+"  ");
			}
			System.out.println();
		}
 }
}