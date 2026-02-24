package View.Listener;

import Business.ModifyUserInfoBusiness;
import Model.Users.User;
import View.Panel.MainFrame;

import javax.swing.*;
import javax.swing.text.JTextComponent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;

public class ModifyUserInfoListener implements ActionListener {

    private final MainFrame frame;
    private User user;
    private JTextField name;
    private JTextField surname;
    private JTextField username;
    private JTextField email;
    private JTextField password;
    private JTextField telephone;
    private JTextField dateOfBirth;
    private JTextField address;
    private JTextField profession;

    public final static String MODIFYUSERINFO_BTN = "modifyuserinfo_btn";

    public ModifyUserInfoListener(MainFrame frame, User user, JTextField nameText, JTextField surnameText, JTextField usernameText, JTextField emailText, JTextField passwordText, JTextField telephoneText, JTextField dateOfBirthText, JTextField addressText, JTextField professionText) {
        this.frame = frame;
        this.user = user;
        this.name = nameText;
        this.surname = surnameText;
        this.username = usernameText;
        this.email = emailText;
        this.telephone = telephoneText;
        this.dateOfBirth = dateOfBirthText;
        this.address = addressText;
        this.profession = professionText;
        this.password = passwordText;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (MODIFYUSERINFO_BTN.equals(action)) {

            String name = this.name.getText();
            String surname = this.surname.getText();
            String username = this.username.getText();
            String email = this.email.getText();
            String password = this.password.getText();
            String telephone = this.telephone.getText();
            Date dateOfBirth = Date.valueOf(this.dateOfBirth.getText());
            String address = this.address.getText();
            String profession = this.profession.getText();

            ModifyUserInfoBusiness modifyUserInfoBusiness = new ModifyUserInfoBusiness(user, name, surname, username, email, password, telephone, dateOfBirth, address, profession);
            modifyUserInfoBusiness.execute();

            JOptionPane.showMessageDialog(null,"Info Modified.\nPlease Login again!");
            frame.showLogin();
        }
    }
}
