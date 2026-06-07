interface Animaltwo
{
	public void animalSound();
	public void sleep();
}

class Pigtwo implements Animaltwo
{
	 public void animalSound()
	{
		System.out.println("The Pig says: wee wee");
	}
	public void sleep()
	{
		System.out.println("Zzz");
	}
}

 class Interface1
{
	public static void main(String[] args)
	{
		Pigtwo myPig = new Pigtwo();
		myPig.animalSound();
		myPig.sleep();
	}
}