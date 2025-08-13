//Implementing all awt components
import java.awt.*;
import java.awt.event.*;

public class AWTComponent {
    public static void main(String[] args) {
        Frame frame = new Frame("Registration Form");
        Label nameLabel = new Label("Name:");
        TextField nameTextField = new TextField(20);

        Label emailLabel = new Label("Email:");
        TextField emailTextField = new TextField(20);

        Label genderLabel = new Label("Gender:");
        CheckboxGroup genderGroup = new CheckboxGroup();
        Checkbox maleCheckbox = new Checkbox("Male", genderGroup, true);
        Checkbox femaleCheckbox = new Checkbox("Female", genderGroup, false);

        Label addressLabel = new Label("Address:");
        TextArea addressTextArea = new TextArea(5, 20);

        Label hobbiesLabel = new Label("Hobbies:");
        Checkbox cricketCheckbox = new Checkbox("Cricket");
        Checkbox badmintonCheckbox = new Checkbox("Badminton");
        Checkbox readingCheckbox = new Checkbox("Reading");
        Checkbox singingCheckbox = new Checkbox("Singing");

        Label educationLabel = new Label("Education:");
        List educationList = new List();
        educationList.add("Engineering");
        educationList.add("Medical");
        educationList.add("Artist");

        Label benefitsLabel = new Label("Benefits of Education:");
        Scrollbar benefitsScrollbar = new Scrollbar(Scrollbar.HORIZONTAL, 0, 10, 0, 100);
		//Scrollbar benefitsScrollbar = new Scrollbar();

        Label countryLabel = new Label("Country:");
        Choice countryChoice = new Choice();
        countryChoice.add("Select");
        countryChoice.add("USA");
        countryChoice.add("Canada");
        countryChoice.add("UK");

        Button submitButton = new Button("Submit");
        frame.setLayout(new GridLayout(11, 2, 10, 10)); 

        frame.add(nameLabel);
        frame.add(nameTextField);

        frame.add(emailLabel);
        frame.add(emailTextField);

        frame.add(genderLabel);
        Panel genderPanel = new Panel(); 
        genderPanel.add(maleCheckbox);
        genderPanel.add(femaleCheckbox);
        frame.add(genderPanel);

        frame.add(addressLabel);
        frame.add(addressTextArea);

        frame.add(hobbiesLabel);
        Panel hobbiesPanel = new Panel(); 
        hobbiesPanel.add(cricketCheckbox);
        hobbiesPanel.add(badmintonCheckbox);
        frame.add(hobbiesPanel);

        frame.add(educationLabel);
        frame.add(educationList);

        frame.add(benefitsLabel);
        frame.add(benefitsScrollbar);

        frame.add(countryLabel);
        frame.add(countryChoice);

        
        Label canvas1 = new Label("Canvas Demo");
		frame.add(canvas1);
		Canvas canvasDemo = new Canvas();
		canvasDemo.setBackground(Color.BLUE);
        frame.add(canvasDemo);

        frame.add(new Label("")); 
        Panel buttonPanel = new Panel(); 
        buttonPanel.add(submitButton);
        frame.add(buttonPanel);

        frame.setSize(400, 600);
        frame.setVisible(true);
    }
	
}