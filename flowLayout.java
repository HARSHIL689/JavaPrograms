//Implementing flow layout
import java.awt.*;

class flowLayout extends Frame
{	
	flowLayout()
	{
		setSize(500,500);
		setTitle("..");
		setVisible(true);
		setLayout(new FlowLayout(10,20,20));
		//Button b1=new Button(".");
		add(new Button("."));
		//Button b2=new Button("..");
		add(new Button(".."),FlowLayout.LEFT);
		//Button b3=new Button("...");
		add(new Button("..."),FlowLayout.LEFT);
		//Button b4=new Button("....");
		add(new Button("...."),FlowLayout.RIGHT);
		//Button b5=new Button(".....");
		add(new Button("....."),FlowLayout.RIGHT);
		
	}
	public static void main(String args[])
	{
		new flowLayout();
	}
}