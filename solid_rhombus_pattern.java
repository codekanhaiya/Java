import java.util.*;
class solid_rhombus_pattern
{
 public static void main(String args[])
 {
	 int m=10;
	 for(int i=1;i<=m;i++)
	 {
		 for(int j=m-i;j>0;j--)
		 {
		 System.out.print(" ");
		 }
		 for(int j=1;j<=m;j++)
		 {
			System.out.print("* ");
		 }
		 System.out.println();
	 }
	 
 }
}