import java.lang.*;

class Throw {
	public static void main(String args[])
	{
		try
		{
			int[] myNumbers={1,2,3,4,5};
			System.out.println(myNumbers[10]);
		}
		catch(Exception e)
		{
			System.out.println("Something went wrong.");
		}
		finally
		{
			System.out.println("The TRY-CATCH block is finished.");
		}
	}
}