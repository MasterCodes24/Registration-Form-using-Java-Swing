import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class registrationform extends JFrame implements ActionListener {

    // Components
    JLabel title, nameLabel, emailLabel, passLabel, genderLabel, courseLabel;

    JTextField nameField, emailField;
    JPasswordField passField;

    JRadioButton male, female;
    ButtonGroup genderGroup;

    JComboBox<String> courseBox;

    JButton registerBtn, resetBtn;

    registrationform() {

        // Frame settings
        setTitle("Registration Form");
        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Title
        title = new JLabel("Student Registration Form");
        title.setBounds(100, 20, 250, 30);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title);

        // Name
        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 80, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 80, 150, 25);
        add(nameField);

        // Email
        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 120, 100, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 120, 150, 25);
        add(emailField);

        // Password
        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 160, 100, 25);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 160, 150, 25);
        add(passField);

        // Gender
        genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 200, 100, 25);
        add(genderLabel);

        male = new JRadioButton("Male");
        male.setBounds(150, 200, 70, 25);

        female = new JRadioButton("Female");
        female.setBounds(220, 200, 80, 25);

        genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        add(male);
        add(female);

        // Course
        courseLabel = new JLabel("Course:");
        courseLabel.setBounds(50, 240, 100, 25);
        add(courseLabel);

        String courses[] = {"BCA", "BTech", "MCA", "MBA"};
        courseBox = new JComboBox<>(courses);
        courseBox.setBounds(150, 240, 150, 25);
        add(courseBox);

        // Buttons
        registerBtn = new JButton("Register");
        registerBtn.setBounds(80, 300, 100, 30);
        registerBtn.addActionListener(this);
        add(registerBtn);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(200, 300, 100, 30);
        resetBtn.addActionListener(this);
        add(resetBtn);

        setVisible(true);
    }

    // Button Actions
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == registerBtn) {

            String name = nameField.getText();
            String email = emailField.getText();
            String password = new String(passField.getPassword());

            String gender = "";
            if (male.isSelected()) gender = "Male";
            if (female.isSelected()) gender = "Female";

            String course = (String) courseBox.getSelectedItem();

            if (name.equals("") || email.equals("") || password.equals("")) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Registration Successful\n\n"
                                + "Name: " + name
                                + "\nEmail: " + email
                                + "\nGender: " + gender
                                + "\nCourse: " + course);
            }
        }

        if (e.getSource() == resetBtn) {

            nameField.setText("");
            emailField.setText("");
            passField.setText("");
            genderGroup.clearSelection();
            courseBox.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {
        new registrationform();
    }
}
