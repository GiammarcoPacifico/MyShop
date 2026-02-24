package View.Panel;

import Business.SessionManager;
import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Users.Customer;
import Model.Users.User;
import View.Listener.EmailListener;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class EmailPanel extends JPanel {

    JComboBox comboBoxTo;

    public EmailPanel(MainFrame frame) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 500, 450);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel button1FormPanel = new JPanel(new GridBagLayout());

        JPanel button2FormPanel = new JPanel(new GridBagLayout());

        JLabel labelTo = new JLabel("To: ");

        comboBoxTo = new JComboBox<>();
        fillComboBox();

        JLabel labelSubject = new JLabel("Subject: ");

        JTextField fieldSubject = new JTextField(16);

        JTextArea textAreaMessage = new JTextArea(10, 25);

        JButton buttonSend = new JButton("SEND");

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        button1FormPanel.add(labelTo, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        button1FormPanel.add(comboBoxTo, gbc);
        //
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        button1FormPanel.add(labelSubject, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        button1FormPanel.add(fieldSubject, gbc);
        //
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(button1FormPanel, gbc);
        //
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.ipadx = 100;
        gbc.ipady = 100;
        formPanel.add(textAreaMessage, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.ipadx = 0;
        gbc.ipady = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(button2FormPanel, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        button2FormPanel.add(buttonSend, gbc);

        EmailListener emailListener = new EmailListener(frame, comboBoxTo, fieldSubject, textAreaMessage);

        buttonSend.setActionCommand(EmailListener.SEND_BTN);
        buttonSend.addActionListener(emailListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }

    public void fillComboBox() {
        User user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER) ;
        IUserDAO userDAO = UserDAO.getInstance();
        ArrayList<Customer> customersList = userDAO.findAllCustomerSubscribedToAPointOfSale(user.getId());

        System.out.println(customersList.toString());
        if (customersList.size() == 0) {
            comboBoxTo.addItem("No Customer Available");
        } else {
            for (Customer customer: customersList) {
                comboBoxTo.addItem(customer.getEmail());
            }
        }
    }
}
