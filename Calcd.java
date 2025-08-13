import java.awt.*;
public class Calcd extends Frame {

	Calcd() 
	{
        setSize(500, 1000);
        setTitle("");
        setVisible(true);
		setLayout(null);
	}
    public void paint(Graphics g) 
	{
		Button d1=new Button("Display");
		d1.setBounds(10,50,480,100);
		add(d1);
		/*Button b1=new Button("1");
		b1.setBounds();
		add(b1);
		Button b2=new Button("2");
		b2.setBounds();
		add(b2);
		Button b3=new Button("3");
		b3.setBounds();
		add(b3);
		Button b4=new Button("4");
		b4.setBounds();
		add(b4);
		Button b5=new Button("5");
		b5.setBounds();
		add(b5);
		Button b6=new Button("6");
		b6.setBounds();
		add(b6);
		Button b7=new Button("7");
		b7.setBounds();
		add(b7);
		Button b8=new Button("8");
		b8.setBounds();
		add(b8);
		Button b9=new Button("9");
		b9.setBounds();
		add(b9);*/
    }
    public static void main(String[] args)
	{
        Calcd frame = new Calcd();
    }
}