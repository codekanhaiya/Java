import java.util.*;
class Calculator{
  public static void main(String args[]){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter First No. :  ");
                   double x = sc.nextDouble();
      System.out.print("Enter Operator :  ");
                   char operator = sc.next().charAt(0);
      System.out.print("Enter Second No. :  ");
                   double y = sc.nextDouble();
  switch (operator){
           case  '+' : System.out.println("Add = "+(x+y));
                 break;
           case '-'  : System.out.println("Subtract = "+(x-y));
                 break;
           case '*' : System.out.println("Multiply = "+(x*y));
                 break;
           case '/' : System.out.println("Quotient = "+(x/y));
                 break;
           case '%' : System.out.println("Reminder = "+(x%y));
                 break;
       default:
			System.out.println("Invalid Operator");
         }
      }
  }