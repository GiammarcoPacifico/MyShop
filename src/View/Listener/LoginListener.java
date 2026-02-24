package View.Listener;

import Business.LoginResult;
import Business.UserBusiness;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginListener implements ActionListener {

    public final static String LOGIN_BTN = "login_btn";

    public final static String SIGNUPVIEW_BTN = "signupview_btn";

    private final MainFrame frame;

    private JTextField username;
    private JPasswordField password;

    public LoginListener(MainFrame frame, JTextField username, JPasswordField password) {
        this.frame = frame;
        this.username = username;
        this.password = password;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (LOGIN_BTN.equals(action)) {
            String username = this.username.getText();
            String password = new String(this.password.getPassword());
            System.out.println("Username: " + username);
            System.out.println("Password: " + password);
            System.out.println("------------------");

            LoginResult result = UserBusiness.getInstance().login(username, password);
            if (result.getResult() == LoginResult.Result.LOGIN_OK) {
                frame.showHome();
                JOptionPane.showMessageDialog(null, result.getMessage());
            } else {
                JOptionPane.showMessageDialog(null, result.getMessage());
            }
        } else if (SIGNUPVIEW_BTN.equals(action)) {
            frame.showRegistration();
        }
    }
}
