package View.UserInfoDecorator;

import Model.Users.User;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GuestInfo extends UserInfo {

    private MainFrame frame;

    private boolean show = false;

    public GuestInfo(MainFrame frame, User user) {
        this.frame = frame;

        JLabel nameLabel = new JLabel("Name: " + user.getName());
        JLabel surnameLabel = new JLabel("Surname: " + user.getSurname());
        JLabel usernameLabel = new JLabel("Username: " + user.getUsername());
        JLabel passwordLabel = new JLabel("Password: ********");
        JLabel emailLabel = new JLabel("Email: " + user.getEmail());
        JLabel telephoneLabel = new JLabel("Telephone: " + user.getTelephone());
        JLabel dateOfBirthLabel = new JLabel("DateOfBirth: " + user.getDateOfBirth());
        JLabel addressLabel = new JLabel("Address: " + user.getAddress());
        JLabel professionLabel = new JLabel("Profession: " + user.getProfession());

        JButton modifyInfo = new JButton("Modify Info");
        JButton showPassword = new JButton("Show Password");

        showPassword.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!show) {
                    passwordLabel.setText("Password: " + user.getPassword());
                    showPassword.setText("Hide Password");
                    show = true;
                } else {
                    passwordLabel.setText("Password: ********");
                    showPassword.setText("Show Password");
                    show = false;
                }
            }
        });

        modifyInfo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.showModifyUserInfo(user);
            }
        });

        infos.add(nameLabel);
        infos.add(surnameLabel);
        infos.add(usernameLabel);
        infos.add(passwordLabel);
        infos.add(emailLabel);
        infos.add(telephoneLabel);
        infos.add(dateOfBirthLabel);
        infos.add(addressLabel);
        infos.add(professionLabel);

        buttons.add(showPassword);
        buttons.add(modifyInfo);
    }
}
