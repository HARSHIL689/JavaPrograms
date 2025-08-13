//Implemenating border layout
import java.awt.*;

class borderLayout extends Frame
{	
	borderLayout()
	{
		setSize(500,500);
		setTitle("..");
		setVisible(true);
		setLayout(new BorderLayout(10,10));
		//Button b1=new Button("one");
		add(new Button("one"),BorderLayout.NORTH);
		Button b2=new Button("two");
		add(b2,BorderLayout.SOUTH);
		Button b3=new Button("three");
		add(b3,BorderLayout.WEST);
		Button b4=new Button("four");
		add(b4,BorderLayout.EAST);
		Button b6=new Button("six");
		add(b6,BorderLayout.CENTER);
		
		
	}
	public static void main(String args[])
	{
		new borderLayout();
	}
}