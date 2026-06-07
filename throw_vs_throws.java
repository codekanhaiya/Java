class throw_vs_throws
{
	public static double area(double r) 
	{
	  
		  
		double ar = 3.14*r*r;
		return ar;
	}
	public static void main(String[] args)
	{
		double a = area(2);
		System.out.println("Circle Area = "+a);

	}
}