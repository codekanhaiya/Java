interface In1
{
	final int a=10;
	default void display()
	{
		System.out.println("Hello");
	}
}

class Pig implements In1
{
	public static void main(String[] args)
	{
		Pig t = new Pig();
		t.display();
	}
}