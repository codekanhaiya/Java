import java.util.Scanner;

public class IncomeTaxCalculator {
    public static void main(String[] arguments)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("——————————————————————————");
        System.out.println("Tax Calculator App \n" + "----- WELCOME ------");
        System.out.println("Enter total person count: ");
        int count = scan.nextInt();
        String[] name_arr = new String[count];
        double[] income_arr = new double[count];
        for (int i=0; i<count; i++)
        {
            System.out.println("Enter Name- "+(i+1)+": " );
            name_arr[i] = scan.next();
            System.out.println("Enter "+name_arr[i]+"'s Annual Income: ");
            income_arr[i] = scan.nextDouble();
            System.out.println("\n");
        }

        calculateTax(name_arr,income_arr,count);

    }

    public static void calculateTax(String[] name_arr, double[] income_arr,int count)
    {
        double[] tax = new double[count];

        for (int i=0; i<count; i++) {
            if (income_arr[i] >= 300000d) {
                tax[i] =  (income_arr[i] * 0.2);    //20% tax
            } else if (income_arr[i] < 300000d && income_arr[i] >= 100000d) {
                tax[i] =  (income_arr[i] * 0.1);    //10% tax
            } else {
                tax[i] = 0;                         //0% tax
            }

        }

         taxPrinting(name_arr,tax,count);

    }

    public static void taxPrinting(String[] name_arr, double[] tax,int count)
    {
        System.out.println(" Names with liable taxes\n" + "——————————————————————————");
        for (int i=0; i<count; i++) {
            System.out.println(name_arr[i]+": \u20B9 "+tax[i]);
        }
        System.out.println("——————————————————————————\nThank you!");
    }


}

