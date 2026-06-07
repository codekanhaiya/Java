

//Abstract clsss
abstract class Animalfour
{
    public abstract void animalSound(); //This is abstract method that is not have a body.
    public void sleep()
    {
        System.out.println("Sleeping Sound: Zzz");
    }
}

class Pigthree extends Animalfour
{
    public void animalSound() //method overriding
    {
        System.out.println("The Pig says: Wee wee");
    }
}

class abstraction
{
    public static void main(String[] a)
    {
        Pigthree myPig = new Pigthree();
        myPig.animalSound();
        myPig.sleep();
    }
}