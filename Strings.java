//Implementing string class
class Strings
{
	public static void main(String args[])
	{
		char [ ] ch={'H', 'e', 'l', 'l', 'o'};
		String s= new String(ch,2,3);
		System.out.println(s);
		
		s= "hello java"; 
		char c=s.charAt(4);
		System.out.println(c);
		
		String s1= "Hello"; 
		String s2="java";
		String s3=s1.concat(s2);
		System.out.println(s3);
		
		char [ ] ch1={'H', 'e', 'l', 'l', 'o'};
		String s4=String.copyValueOf(ch1,2,3);
		System.out.println(s4);
		
		String s5= "welcome to java";
		boolean b=s5.endsWith("java");
		System.out.println(b);
		b=s5.startsWith("java");
		System.out.println(b);
		
		String s6= "java"; 
		String s7="JAVA";
		boolean d=s6.equalsIgnoreCase(s7);
		System.out.println(d);
	}
}