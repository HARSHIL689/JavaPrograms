//Implementing grid layout
import java.awt.*;

class gridLayout extends Frame
{	
	gridLayout()
	{
		setSize(500,500);
		setTitle("..");
		setVisible(true);
		setLayout(new GridLayout(4,5,10,10));
		//Button b1=new Button(".");
		add(new Button("."));
		//Button b2=new Button("..");
		add(new Button(".."));
		//Button b3=new Button("...");
		add(new Button("..."));
		//Button b4=new Button("....");
		add(new Button("...."));
		//Button b5=new Button(".....");
		add(new Button("....."));
		
	}
	public static void main(String args[])
	{
		new gridLayout();
	}
}