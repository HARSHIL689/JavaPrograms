//Implementing setBounds method
import java.awt.*;

class nullLayout extends Frame
{	
	nullLayout()
	{
		setSize(500,500);
		setTitle("..");
		setVisible(true);
		setLayout(null);
		Button b1=new Button("one");
		b1.setBounds(100,100,50,50);
		add(b1);
		
		
	}
	public static void main(String args[])
	{
		new nullLayout();
	}
}