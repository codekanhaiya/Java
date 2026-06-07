import java.util.*;
class result{
public static void main(String args[]){
	int z;
 do{
        int b=0;
    System.out.println("For input  -  1\nFor result  -  0");
    Scanner sc = new Scanner(System.in);
    int a  = sc.nextInt();
       if (a==1){
            System.out.print("Give the student marks :   ");
              b = sc.nextInt();
          } else{
                  if (b >= 90){
                           System.out.println("This is good.");}
                  else if (b <= 89 && b >= 60){
                           System.out.println("This is also good.");}
                  else if (b <=59 && b >= 0){
                           System.out.println("This is good as well.");}
                  else{
                           System.out.println("Please give No. out of 100");}
                 }
       System.out.println("To continue the process push 5");
        //int  choice  = sc.nextInt();
        z = sc.nextInt();
}while(z==5);
   }
 }
