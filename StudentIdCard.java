import java.util.Scanner;


public class StudentIdCard {
    public static void main(String[] args) {
        String name;
        float age;
        String bloodGroup;
        String color;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your name: ");
        name=scan.nextLine();
        System.out.println("Enter your age: ");
        age=scan.nextFloat();
        System.out.println("Enter your blood-group: ");
        bloodGroup=scan.next();

        if(age>=20){
            color="RED";
        } else if (age>=15&&age<20) {
            color="BLUE";
        } else if (age>=10&&age<15) {
            color="YELLOW";
        }else {
            color="NOT DEFINED!";
        }

        System.out.println("_______________________");
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
        System.out.println("Blood Group : "+bloodGroup);
        System.out.println("_______________________");
        System.out.println("Your group is "+color);
        System.out.println("_______________________");
    }
}