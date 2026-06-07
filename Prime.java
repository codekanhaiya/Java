import java.util.*;
class Prime{
  public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
         System.out.println("Please give me No. to check that the no. is prime or not:  ");
              int a = sc.nextInt();
                   int flag=0;
            for (int i =1; i<=a;i++){
                      if (a%i==0){
                                    flag++;}
                         }
                           if (flag ==2){
                                    System.out.println(a+" is prime No.");
                                       }
                            else{
                                           System.out.println(a+" is not prime No.");
                                        }
            }
    }                       