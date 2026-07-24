import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
<applet code="LoginApplet" width="350" height="200">
</applet>
*/

@SuppressWarnings("deprecation") // JApplet is deprecated in modern Java but kept for exam requirements
public class LoginApplet extends JApplet implements ActionListener {
    
    // Declare GUI Components
    private JLabel lblUsername;
    private JLabel lblPassword;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnReset;

    @Override
    public void init() {
        // Set up a simple, clean grid layout
        this.setLayout(new GridLayout(4, 2, 10, 10));

        // Initialize UI components
        lblUsername = new JLabel("  User Name:");
        txtUsername = new JTextField(15);

        lblPassword = new JLabel("  Password:");
        txtPassword = new JPasswordField(15);

        btnLogin = new JButton("Login");
        btnReset = new JButton("Reset");

        // Register ActionListeners to capture button clicks
        btnLogin.addActionListener(this);
        btnReset.addActionListener(this);

        // Add components to the JApplet container
        this.add(lblUsername);
        this.add(txtUsername);
        this.add(lblPassword);
        this.add(txtPassword);
        this.add(btnLogin);
        this.add(btnReset);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Check if the source of the click was the Login button
        if (e.getSource() == btnLogin) {
            String enteredUsername = txtUsername.getText();
            String enteredPassword = new String(txtPassword.getPassword());

            // Validate against the exact credentials required
            if (enteredUsername.equals("WAINAINA") && enteredPassword.equals("password123")) {
                // Success dialog matches the requested text
                JOptionPane.showMessageDialog(this, 
                        "Login Successful", 
                        "Message", 
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                // Error dialog matches the requested text and uses an error icon style
                JOptionPane.showMessageDialog(this, 
                        "Incorrect username or password", 
                        "Message", 
                        JOptionPane.ERROR_MESSAGE);
            }
        } 
        // Check if the source of the click was the Reset button
        else if (e.getSource() == btnReset) {
            txtUsername.setText("");
            txtPassword.setText("");
        }
    }
}
