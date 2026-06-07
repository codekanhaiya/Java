
 class Overriding
 {
	 public static void main(String [] args)
	 {
		 Dog d1 = new Dog();
		 Animalthree a1 = new Animalthree();
		 
            d1.eat();
	/*a1.eat();*/
			
			//eat() method of animal class is overridden by base eat();
			
			Animalthree a2 = new Dog();
			a2.eat();
			
	/*Dog d2 = new Animal();
			d2.eat();*/
	 }
 }

 class Animalthree
{
	void eat()
	{
		System.out.println("Eat() meathod of base class.\n Eating");
	}
}

 class Dog extends Animalthree
 {
	 void eat()
	 {
		 System.out.println("Eat() method of derived class.\n Dog is eating.");
	 }
 }
 