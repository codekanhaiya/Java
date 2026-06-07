//Program, to find of AREA of any rectangle, with the help of OBJECT & CLASS
import java.util.*;
import java.lang.*;


class myClass1
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		System.out.print("\nGive the LENGTH: ");
		int a = scan.nextInt();
		System.out.print("\nGive the WIDTH: ");
		int b = scan.nextInt();
		// class "abc" ka object hai - "obj"
		abc obj = new abc();
		// user define method ki calling
		obj.input(a,b);
		obj.area();
		obj.display();
	}
}
class abc
{
	int len,wid,ar;
	void input(int x,int y)
	{
		len = x; wid = y;
	}
	void area()
	{
		ar = len*wid;
	}
	void display()
	{
		System.out.println("Area = "+ar);
	}
}