//Implementing gridbagLayout
import java.awt.*;

class gridbagLayout extends Frame
{	
	gridbagLayout()
	{
		setSize(500,500);
		setTitle("...");
		setVisible(true);
		GridBagLayout g=new GridBagLayout();
		setLayout(g);
		GridBagConstraints gbc=new GridBagConstraints();
		
		/*cbg.fill=GridBagConstraints.HORIZONTAL;
		cbg.gridx=0;
		cbg.gridy=0;
		add(new Button("b1"),cbg);
		
		cbg.gridx=1;
		cbg.gridy=0;
		add(new Button("b2"),cbg);
		
		cbg.gridx=0;
		cbg.gridy=1;
		cbg.gridheight=2;
		add(new Button("b3"),cbg);
		
		cbg.gridx=1;
		cbg.gridy=1;
		cbg.gridheight=2;
		add(new Button("b4"),cbg);
		
		cbg.gridx=0;
		cbg.gridy=2;
		cbg.gridwidth=2;
		add(new Button("b5"),cbg);*/
		
	//gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.gridx = 0;  
    gbc.gridy = 0;  
	gbc.weightx = 0;
	gbc.weighty = 0;
    this.add(new Button("Button One"), gbc); 
	
    gbc.gridx = 1;  
    gbc.gridy = 0;  
    add(new Button("Button two"), gbc);  
    
	gbc.ipady = 30;
	gbc.ipadx = 30;
    gbc.gridx = 0;  
    gbc.gridy = 1;  
    add(new Button("Button Three"), gbc);  
    gbc.gridx = 1;  
    gbc.gridy = 1;  
    add(new Button("Button Four"), gbc); 
	gbc.fill = GridBagConstraints.HORIZONTAL;  
	gbc.ipady = 0;
	gbc.ipadx = 0;
    gbc.gridx = 0;  
    gbc.gridy = 2;  
    gbc.gridwidth = 2;  
    add(new Button("Button Five"), gbc); 
	}
	public static void main(String args[])
	{
		new gridbagLayout();
	}
}