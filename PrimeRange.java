//Print all prime numbers between 100&200

import java.util.*;
class PrimeRange
{
  public static void main(String args[])
  {
     System.out.println("Give the Range: ");
	 Scanner scan = new Scanner(System.in);
	 int a = scan.nextInt();
	 System.out.print(" to ");
	 int b = scan.nextInt();
	 
	 
	 System.out.println("Prime number:- ");
	 int num ,flag=0;
	 for(num = a; num<=b; num++)
	 {
		 for(int i = 2;i<num;i++)
		 {
			 if(num%i==0)
			 {
				 flag++;
			 }
		 }
		 if(flag==0)
			 System.out.println(num);
		 flag=0;
	 }
      
  }
}	