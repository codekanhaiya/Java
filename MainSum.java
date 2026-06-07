//Used of object and class,program of the Sum
import java.util.*;
class myclass
{
	int x,y,add;
	public void input(int a,int b)
	{
		x=a;
		y=b;
	}
	public void Sum()
	{ 
		add=x+y;
	}
	public void display()
	{
		System.out.println("Sum = "+ add);
	}
}

class MainSum{
	public static void main(String args[])
		{
			myclass p = new myclass(); //here "p" is the object of user define class "myclass"
            Scanner sc = new Scanner(System.in);
				int m = sc.nextInt();
				int n = sc.nextInt();
				p.input(m,n);
				p.Sum();
				p.display();
		}
}