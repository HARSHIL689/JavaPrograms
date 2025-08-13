//Implementing Instance of concept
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
class IOf
{
	public static void main(String args[])
	{
			parent p1=new parent();
			parent p2=new child();
			child c1=new child();
			child c2=(child)p2;
			if(p2 instanceof child)
			{
				System.out.println("w");
			}
			else
				System.out.println("L");
	}
}