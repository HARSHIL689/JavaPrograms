//Implementing calculator in terminal
class Calc
{
	public static void main(String args[])
	{
		String s1=args[0];String s3=args[2];
		double a=Double.parseDouble(s1);
		double b=Double.parseDouble(s3);
		String c=args[1];
		switch(c)
		{
			case "+":
			System.out.println(a+b);
			break;
			case "-":
			System.out.println(a-b);
			break;
			case "*":
			System.out.println(a*b);
			break;
			case "/":
			System.out.println(a/b);
			break;
			case "%":
			System.out.println(a%b);
			break;
		}
	}
}