

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args)
    {

        Scanner ref = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = ref.nextInt();
        int flag1=num/100;
        int flag2=num/1000;
        int rev=0;
        if(flag1>0&&flag2<=0){
            System.out.println("Actually 3 digit in this Number.");

            while(num>0)
            {
                int i = num%10;
                rev=rev*10+i;
                num=num/10;
            }
            System.out.println("Reverse number = "+rev);
        }
        else{
            System.out.println("It is not 3 digit number.");
        }


    }
}
