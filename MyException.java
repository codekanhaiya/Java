public class MyException {
    public static void main(String[] args) {

        System.out.println("Strat");


        try{
            String str =" Kanhaiya ";
            String s = str.concat("Hello");
            System.out.println(s);
        }catch(NullPointerException exp)
        {
            System.out.println(exp);
        }
        finally {
            System.out.println("Finally block is executed in any case.");
        }


        System.out.println("End");

//        Few commonly encountered Exceptions in Java:
//
//        Casting: ClassCastException
//        Arrays: ArrayIndexOutOfBoundsException, NullPointerException
//        IO: IOException, FileNotFoundException, EOFException
//        Threads: InterruptedException, SecurityException, IllegalThreadStateException
//        Potentially common to all situations: NullPointerException, IllegalArgumentException
//
//        If you are curious to know more about any of the above-mentioned Exceptions, then please Google them for your extra knowledge.





    }
}
