

public class InheritanceNeed {
  public static void main(String[] arg){
      System.out.println("__________________________");

      dog dog1 = new dog();
      dog1.name="Labrador";
      dog1.color="Brown";
      dog1.bark();
      dog1.run();

      System.out.println("__________________________");

      cat cat1 = new cat();
      cat1.name="Persian Cat";
      cat1.pattern="Tabby";
      cat1.meow();
      cat1.run();

      System.out.println("__________________________");

      animal animal1 = new animal();
      animal1.name="Animal";
      animal1.run();

      System.out.println("__________________________");

  }
}

class animal{
    String name;
    public void run(){
        System.out.println("Animal is running");
    }
}

class dog extends animal{
    String color;
    public void bark(){
        System.out.println("Bow! Bow!");
    }
}

class cat extends animal{
    String pattern;
    public void meow(){
        System.out.println("Meow! Meow!");
    }
}
