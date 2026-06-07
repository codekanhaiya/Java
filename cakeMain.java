

import java.util.Scanner;

public class cakeMain {

    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Cake-Name: ");
        cake obj = new cake();
        obj.cakeName=scan.nextLine();
        obj.price=500f;
        obj.flavour="Orange";
        obj.isAvailable=true;

        obj.cakeInfo();
    }

}
