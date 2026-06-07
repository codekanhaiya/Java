//Calculate the x^y where x=3,y=5
import java.util.*;
class power
{
	public static void main(String[] args)
	{
      int x=25,z=1,y=4  ;
		for(int i=1;i<=y;i++)
			z=z*x;
			
		System.out.println("25^"+y+"="+z);
	}
}