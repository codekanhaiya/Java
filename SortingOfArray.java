import java.util.Scanner;

public class SortingOfArray {
    public static void main(String[] kanhaiya)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("How many digits will you Enter: ");
        int digit = scan.nextInt();
        int array[] = new int[digit];
        for(int i=0; i<array.length; i++)
        {
            System.out.print("Array ["+i+"]  = ");
            array[i]= scan.nextInt();
        }
        System.out.println("Actual array -> ");
        for(int i=0; i<array.length; i++)
        {
            System.out.print( array[i]+ ",");
        }

        //bubble sort

        for(int i=0; i<array.length-1; i++)  //counter loop
        {
            for (int j=0; j<array.length-i-1;j++)    //indexing loop
            {
                if(array[j] > array[j+1]){
                    //swap
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
        System.out.println("\nAscending Order Array -> ");
        for(int i=0; i<array.length; i++)
        {
            System.out.print(array[i]+ ",");
        }

//        {Accept an array from a user, duplicate it by creating a similar array and then try to compare it by equating both arrays (using the == operator).
//        The result will be false as the duplicate arrays won't be equal to each other.
//        Try to find the reason behind it and also make the same by using a different function (you might need the help of the internet for this).}

    }
}