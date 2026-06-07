
public class Casting
{
	public static void main(String[] args)
	{
	//Upcasting
	parent p = new child();
		  p.name = "Hello Friends.";
		  System.out.println(p.name);
		  p.method();
		  
	//Downcasting
	child c = (child)p
	
	;
	c.id=1;
	System.out.println(c.name);
	System.out.println(c.id);
	c.method();
}
}

class parent
{
	String name;
	void method()
	{
		System.out.println("Method() from Parent");
	}
}

class child extends parent
{
	int  id;
	@ Override void method()
	{
		System.out.println("Method from Child");
	}
}
