package View.Listener;

import Business.LoginResult;
import Business.SignUpBusiness;
import Business.UserBusiness;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;

public class SignUpListener implements ActionListener {
    private final MainFrame frame;
    private JTextField name;
    private JTextField surname;
    private JTextField username;
    private JTextField email;
    private JTextField telehpone;
    private JTextField dateOfBirth;
    private JTextField address;
    private JTextField profession;
    private JPasswordField password;
    public final static String SIGNUP_BTN = "signup_btn";

    public SignUpListener(MainFrame frame, JTextField name, JTextField surname, JTextField username, JTextField email, JTextField telehpone, JTextField dateOfBirth, JTextField address, JTextField profession, JPasswordField password) {
        this.frame = frame;
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.email = email;
        this.telehpone = telehpone;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.profession = profession;
        this.password = password;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (SIGNUP_BTN.equals(action)) {
            String name = this.name.getText();
            String surname = this.surname.getText();
            String username = this.username.getText();
            String email = this.email.getText();
            String telephone = this.telehpone.getText();
            Date dateOfBirth = Date.valueOf(this.dateOfBirth.getText());
            String address = this.address.getText();
            String profession = this.profession.getText();
            String password = new String(this.password.getPassword());
            System.out.println("Username: " + username);
            System.out.println("Password: " + password);
            System.out.println("------------------");
            SignUpBusiness signUpBusiness = new SignUpBusiness(name, surname, username, email, password, telephone, dateOfBirth, address, profession);
            signUpBusiness.confirm();
            LoginResult result = UserBusiness.getInstance().login(username, password);
            if (result.getResult() == LoginResult.Result.LOGIN_OK) {
                frame.showHome();
            } else {
                JOptionPane.showMessageDialog(null, result.getMessage());
            }
        }
    }

}
