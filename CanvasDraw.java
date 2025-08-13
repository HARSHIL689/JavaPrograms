import java.awt.*;
import java.awt.event.*;
class CanvasDraw extends Frame implements ItemListener
{
	Checkbox c1,c2;
	Canvas c;
	int rect=0;int circ=0;
	CanvasDraw()
	{
		setSize(500,500);
		setVisible(true);
		setLayout(new FlowLayout());
		CheckboxGroup cbg=new CheckboxGroup();
		c1=new Checkbox("rect",cbg,false);
		c2=new Checkbox("circle",cbg,false);
		c1.addItemListener(this);
		c2.addItemListener(this);
		add(c1,cbg);
		add(c2,cbg);
		c=new Canvas()
		{
			public void paint(Graphics g)
			{
				g.setColor(Color.WHITE);
				if(rect==1)
					g.drawRect(25,25,75,25);
				if(circ==1)
					g.drawOval(25,25,75,25);
			}
		};
		c.setSize(100,100);
		c.setVisible(true);
		c.setBackground(Color.BLACK);
		add(c);
	}
	public void itemStateChanged(ItemEvent e)
	{
		if(e.getSource()==c1)
		{
			rect=1;
			circ=0;
		}
		if(e.getSource()==c2)
		{
			circ=1;
			rect=0;
		}
		c.repaint();
	}
	
	public static void main(String args[])
	{
		new CanvasDraw();
	}
}