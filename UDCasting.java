//Implementing up down casting
class parent
{
	int id=10;
	void show(){System.out.println("parent");}
}
class child extends parent
{
	String name="harshil";
	void show(){System.out.println("child");}
}
class UDCasting
{
	public static void main(String args[])
	{
		parent p=new child();
		child c=(child)p;
		//System.out.println(p.name);
		System.out.println(p.id);
		System.out.println(c.name);
		System.out.println(c.id);
		p.show();
		c.show();
	}
}