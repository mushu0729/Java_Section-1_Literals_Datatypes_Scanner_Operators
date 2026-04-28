class Concatination
{
	public static void main (String [] args)
	{
		String name="MUSHU";
		int age=20;
		double height=5.8;
		int a=20;
		int b=30;
		System.out.println("the sum: " + (a+b));// if we use +a+b then it will print 							2030, so we have to use +(a+b) to get 							added result
		System.out.println("Name: " +name);
		System.out.println("Age: " +age);
		System.out.println("Height: " +height);
		System.out.println("Name: "+ name + " Age " + age + " Height " + height);
		System.out.println("The sum of "+a+ " and " +b+ " is "+ (a+b));
	}

}