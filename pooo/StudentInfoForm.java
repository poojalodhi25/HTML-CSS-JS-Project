import java.awt.*;
import java.awt.event.*;

public class StudentInfoForm extends Frame implements ActionListener {
    
    // Labels
    Label nameLabel, dobLabel, genderLabel, courseLabel, addressLabel, phoneLabel, reasonLabel;
    
    // TextFields
    TextField nameField, dobField, phoneField;
    
    // TextArea for Address
    TextArea addressArea;
    
    // Checkbox for gender
    Checkbox maleCheckbox, femaleCheckbox;
    
    // ComboBox for course selection
    Choice courseChoice;
    
    // CheckboxGroup for reason selection
    CheckboxGroup reasonGroup;
    Checkbox healthReason, personalReason, financialReason, transferReason, otherReason;
    
    // Submit Button
    Button submitButton;
    
    public StudentInfoForm() {
        // Setting the frame
        setTitle("Student Information Form");
        setSize(400, 600);
        setLayout(new FlowLayout());
        
        // Initializing labels
        nameLabel = new Label("Full Name:");
        dobLabel = new Label("Date of Birth:");
        genderLabel = new Label("Gender:");
        courseLabel = new Label("Course/Program:");
        addressLabel = new Label("Address:");
        phoneLabel = new Label("Phone Number:");
        reasonLabel = new Label("Reason for Withdrawal:");

        // Initializing text fields
        nameField = new TextField(30);
        dobField = new TextField(10);
        phoneField = new TextField(15);
        
        // Initializing text area for address
        addressArea = new TextArea(5, 30);
        
        // Initializing checkboxes for gender
        maleCheckbox = new Checkbox("Male");
        femaleCheckbox = new Checkbox("Female");
        
        // Initializing choice for course/program selection
        courseChoice = new Choice();
        courseChoice.add("Computer Science");
        courseChoice.add("Business Administration");
        courseChoice.add("Electrical Engineering");
        courseChoice.add("Mechanical Engineering");
        
        // Initializing checkbox group for reasons
        reasonGroup = new CheckboxGroup();
        healthReason = new Checkbox("Health Issues", reasonGroup, false);
        personalReason = new Checkbox("Personal Reasons", reasonGroup, false);
        financialReason = new Checkbox("Financial Issues", reasonGroup, false);
        transferReason = new Checkbox("Transfer to Another Institution", reasonGroup, false);
        otherReason = new Checkbox("Other", reasonGroup, false);
        
        // Initializing submit button
        submitButton = new Button("Submit");
        submitButton.addActionListener(this);
        
        // Adding components to the frame
        add(nameLabel);
        add(nameField);
        add(dobLabel);
        add(dobField);
        add(genderLabel);
        add(maleCheckbox);
        add(femaleCheckbox);
        add(courseLabel);
        add(courseChoice);
        add(addressLabel);
        add(addressArea);
        add(phoneLabel);
        add(phoneField);
        add(reasonLabel);
        add(healthReason);
        add(personalReason);
        add(financialReason);
        add(transferReason);
        add(otherReason);
        add(submitButton);
        
        // Closing window action
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
        
        setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText();
            String dob = dobField.getText();
            String gender = maleCheckbox.getState() ? "Male" : "Female";
            String course = courseChoice.getSelectedItem();
            String address = addressArea.getText();
            String phone = phoneField.getText();
            String reason = "";
            
            if (healthReason.getState()) reason = "Health Issues";
            else if (personalReason.getState()) reason = "Personal Reasons";
            else if (financialReason.getState()) reason = "Financial Issues";
            else if (transferReason.getState()) reason = "Transfer to Another Institution";
            else if (otherReason.getState()) reason = "Other";

            // Output the captured information
            System.out.println("Student Information:");
            System.out.println("Name: " + name);
            System.out.println("Date of Birth: " + dob);
            System.out.println("Gender: " + gender);
            System.out.println("Course: " + course);
            System.out.println("Address: " + address);
            System.out.println("Phone Number: " + phone);
            System.out.println("Reason for Withdrawal: " + reason);
        }
    }

    public static void main(String[] args) {
        new StudentInfoForm();
    }
}
