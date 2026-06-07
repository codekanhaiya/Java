import java.util.Scanner;

public class NameSwapping {
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Ist Name: ");
        String a=scan.nextLine();
        System.out.println("Enter IInd Name: ");
        String b =scan.nextLine();

        System.out.println("Before swapping");
        System.out.println("Ist Name: "+a);
        System.out.println("IInd Name: "+b);

        String c =a;
        a=b;
        b=c;
        System.out.println("After swapping");
        System.out.println("Ist Name: "+a);
        System.out.println("IInd Name: "+b);
    }
}
