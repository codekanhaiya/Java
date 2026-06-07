
import java.util.Scanner;

public class rectangleMain {

    public static void main(String[] args){

        double l,b;
        Scanner scan = new Scanner(System.in); //scan is a reference variable
        rectangle rec1 = new rectangle();
        System.out.println("Enter the Length: ");
        l = scan.nextDouble();
        System.out.println("Enter the Breadth: ");
        b = scan.nextDouble();

        rec1.setBreadth(b);
        rec1.setLength(l);

        rec1.getArea();
        rec1.getPerimeter();
    }

}

