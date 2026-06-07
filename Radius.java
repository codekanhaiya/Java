import java.util.*;
class Radius{
 public static void main(String args[]){
   Scanner sc = new Scanner(System.in);
   double r = sc.nextDouble();
   System.out.println("Diameter:  "+2*r);
   System.out.println("Circumfrence:  "+(2*22*r)/7);
   System.out.println("Area:  "+(22*r*r)/7);
  }
}