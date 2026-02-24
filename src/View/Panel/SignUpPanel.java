package View.Panel;

import View.Listener.SignUpListener;

import javax.swing.*;
import java.awt.*;

public class SignUpPanel extends JPanel {

    public SignUpPanel(MainFrame frame) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 500, 400);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JLabel infoLabel = new JLabel("<html><h3><b>Fill in the field in order to complete the registration!</b></h3></html>");

        JTextField nameField = new JTextField(15);
        JLabel nameLabel = new JLabel("Name: ");

        JTextField surnameField = new JTextField(15);
        JLabel surnameLabel = new JLabel("Surname: ");

        JTextField usernameField = new JTextField(15);
        JLabel usernameLabel = new JLabel("Username: ");

        JTextField emailField = new JTextField(15);
        JLabel emailLabel = new JLabel("Email: ");

        JTextField telephoneField = new JTextField(10);
        JLabel telephoneLabel = new JLabel("Telephone: ");

        JTextField dateOfBirthField = new JTextField(10);
        JLabel dateOfBirthLabel = new JLabel("Date of birth(AAAA-MM-GG): ");

        JTextField addressField = new JTextField(15);
        JLabel addressLabel = new JLabel("Address: ");

        JTextField professionField = new JTextField(15);
        JLabel professionLabel = new JLabel("Profession: ");

        JPasswordField passwordField = new JPasswordField(15);
        JLabel passwordLabel = new JLabel("Password: ");

        JButton registerButton = new JButton("Register");

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(infoLabel, gbc);
        //
        gbc.gridwidth = 1;
        //
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(nameLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(nameField, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(surnameLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(surnameField, gbc);
        //
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(usernameLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(usernameField, gbc);
        //
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(passwordField, gbc);
        //
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(emailLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(emailField, gbc);
        //
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(telephoneLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(telephoneField, gbc);
        //
        gbc.gridy = 7;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(dateOfBirthLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(dateOfBirthField, gbc);
        //
        gbc.gridy = 8;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(addressLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(addressField, gbc);
        //
        gbc.gridy = 9;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(professionLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(professionField, gbc);
        //
        gbc.gridy = 10;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(registerButton, gbc);

        SignUpListener signUpListener = new SignUpListener(frame, nameField, surnameField, usernameField, emailField, telephoneField, dateOfBirthField, addressField, professionField, passwordField);

        registerButton.setActionCommand(SignUpListener.SIGNUP_BTN);
        registerButton.addActionListener(signUpListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
