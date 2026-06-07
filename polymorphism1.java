class polymorphism1
{
	public static void main(String[] args)
	{
		Animalone myAnimal =  new Animalone();
		Animalone myPig = new Pigone();
		Animalone myDog = new Dogone();
		
		myAnimal.animalSound();
		myDog.animalSound();
		myPig.animalSound();
	}
}

class Animalone
{
  public void animalSound()
  {
	  System.out.println("The animal makes a sound.");
  }
}

class Pigone extends Animalone
{
	public void animalSound()
	{
		System.out.println("The pig says: Wee wee");
	}
}

class Dogone extends Animalone
{
	public void animalSound()
	{
		System.out.println("The dog says: Bow bow");
	}
}

