//implementing card layout
import java.awt.*;

class cardLayout extends Frame
{	
	cardLayout()
	{
		setSize(500,500);
		setTitle("...");
		setVisible(true);
		CardLayout c1=new CardLayout(10,10);
		setLayout(c1);
		
		Panel p1=new Panel();Panel p2=new Panel();Panel p3=new Panel();
		
		p1.add(new Button("submit"));p1.add(new Button("cancel"));
		p2.add(new Label("show"));p2.add(new Label("cancel"));
		
		add(p1,"Card1");
		add(p2,"Card2");
		add(p3,"Card3");
		
		c1.first(this);
		c1.last(this);
		c1.previous(this);
		c1.next(this);
		c1.next(this);
		//c1.show(this,"Card3");
		
	}
	public static void main(String args[])
	{
		new cardLayout();
	}
}