import java.util.Arrays;
import java.util.Scanner;

public class hello {
    public static  void main(String[] ar) {
        for (int count = 1; count <= 7; count++) {
            System.out.println("Hello Java");
        }

          //Factorial program

        int fact =1,i;
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number to find factorial: ");
        int a =scan.nextInt();
        for (i=a;i>0;i--)
        {
            fact=fact*i;
        }
        System.out.println("Factorial = "+fact);

//        Prime number program
        int flag=0;
        System.out.println("Enter a number to find Prime number: ");
         a =scan.nextInt();
        for (i=2;i<a;i++)
        {
            if (a%i==0){
                flag++;
                System.out.println("Not Prime Number");
                break;
            }
        }
        if (flag==0)
        {
            System.out.println("Prime Number");
        }

//        2D array

        int arr [][] = {
                {1,5,6,8},
                {2,3,4,7},
                {9}
        };
            ;
        int sum=0;
        for(int row=0 ;row<arr.length;row++)
        {
            for (int col=0 ;col<arr[row].length;col++){
                sum=sum+arr[row][col];
                System.out.print(arr[row][col]+" ");
            }
            System.out.println();

        }
        System.out.println("Sum = "+sum);

        String word = "Hello";
        String abc= new String("Hello");

        System.out.println(word.equals(abc)); //values are compared
        System.out.println(word == abc); //object are compared
    }
}
