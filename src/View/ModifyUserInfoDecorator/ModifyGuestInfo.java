package View.ModifyUserInfoDecorator;

import Model.Users.User;
import View.Listener.ModifyUserInfoListener;
import View.Panel.MainFrame;

import javax.swing.*;

public class ModifyGuestInfo extends ModifyUserInfo {

    private MainFrame frame;

    private User user;

    public ModifyGuestInfo(MainFrame frame, User user) {

        this.frame = frame;
        this.user = user;

        JLabel nameLabel = new JLabel("Name: ");
        JLabel surnameLabel = new JLabel("Surname: ");
        JLabel usernameLabel = new JLabel("Username:");
        JLabel emailLabel = new JLabel("Email:");
        JLabel passwordLabel = new JLabel("Password:");
        JLabel telephoneLabel = new JLabel("Telephone: ");
        JLabel dateOfBirthLabel = new JLabel("DateOfBirth: ");
        JLabel addressLabel = new JLabel("Address: ");
        JLabel professionLabel = new JLabel("Profession: ");

        JTextField nameText = new JTextField(user.getName());
        nameText.setBounds(0,0, 20, 3);

        JTextField surnameText = new JTextField(user.getSurname());
        surnameText.setBounds(0,0, 20, 3);

        JTextField usernameText = new JTextField(user.getUsername());
        usernameText.setBounds(0,0, 20, 3);

        JTextField emailText = new JTextField(user.getEmail());
        emailText.setBounds(0,0, 20, 3);

        JTextField passwordText = new JTextField(user.getPassword());
        passwordText.setBounds(0,0, 20, 3);

        JTextField telephoneText = new JTextField(user.getTelephone());
        telephoneText.setBounds(0,0, 20, 3);

        JTextField dateOfBirthText = new JTextField(String.valueOf(user.getDateOfBirth()));
        dateOfBirthText.setBounds(0,0, 20, 3);

        JTextField addressText = new JTextField(user.getAddress());
        addressText.setBounds(0,0, 20, 3);

        JTextField professionText = new JTextField(user.getProfession());
        professionText.setBounds(0,0, 20, 3);

        JButton modifyInfo = new JButton("Modify Info");

        ModifyUserInfoListener modifyInfoListener = new ModifyUserInfoListener(frame, user, nameText, surnameText, usernameText, emailText, passwordText, telephoneText, dateOfBirthText, addressText, professionText);
        modifyInfo.setActionCommand(ModifyUserInfoListener.MODIFYUSERINFO_BTN);
        modifyInfo.addActionListener(modifyInfoListener);

        labels.add(nameLabel);
        labels.add(surnameLabel);
        labels.add(usernameLabel);
        labels.add(passwordLabel);
        labels.add(emailLabel);
        labels.add(telephoneLabel);
        labels.add(dateOfBirthLabel);
        labels.add(addressLabel);
        labels.add(professionLabel);

        textFields.add(nameText);
        textFields.add(surnameText);
        textFields.add(usernameText);
        textFields.add(emailText);
        textFields.add(passwordText);
        textFields.add(telephoneText);
        textFields.add(dateOfBirthText);
        textFields.add(addressText);
        textFields.add(professionText);

        buttons.add(modifyInfo);

    }
}
