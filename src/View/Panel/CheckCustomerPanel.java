package View.Panel;

import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Users.Customer;
import Model.Users.Manager;
import View.Listener.CheckCustomerListener;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;

public class CheckCustomerPanel extends JPanel {

    public CheckCustomerPanel(MainFrame frame, Manager manager) {

        IUserDAO userDAO = UserDAO.getInstance();
        ArrayList<Customer> customers = userDAO.findAllCustomerSubscribedToAPointOfSale(manager.getId());
        Iterator<Customer> customersIterator = customers.iterator();

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 550, 300);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JLabel infoLabel = new JLabel("<html><h2><b>Check Customers</b></h2></html>");

        JLabel usernameInfoLabel = new JLabel("<html><h3><b>USERNAME</b></h3></html>");

        JLabel emailInfoLabel = new JLabel("<html><h3><b>EMAIL</b></h3></html>");

        JLabel statusInfoLabel = new JLabel("<html><h3><b>STATUS</b></h3></html>");

        JLabel changeLabel = new JLabel("<html><h3><b>CHANGE</b></h3></html>");

        JLabel removeLabel = new JLabel("<html><h3><b>REMOVE</b></h3></html>");

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.gridx = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(infoLabel, gbc);
        //
        gbc.gridy = 1;
        //
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(usernameInfoLabel, gbc);
        //
        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(emailInfoLabel, gbc);
        //
        gbc.gridx = 2;
        gbc.insets = new Insets(5, 0, 0, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(statusInfoLabel, gbc);
        //
        gbc.gridx = 3;
        gbc.insets = new Insets(5, 0, 0, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(changeLabel, gbc);
        //
        gbc.gridx = 4;
        gbc.insets = new Insets(5, 0, 0, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(removeLabel, gbc);
        //
        gbc.gridy = 2;
        //
        while (customersIterator.hasNext()) {
            Customer customer = customersIterator.next();

            JLabel usernameLabel = new JLabel(customer.getUsername());

            JLabel emailLabel = new JLabel(customer.getEmail());

            JLabel statusLabel = new JLabel(customer.getStatus().toString());

            gbc.gridx = 0;
            gbc.insets = new Insets(5, 0, 0, 10);
            gbc.anchor = GridBagConstraints.CENTER;
            formPanel.add(usernameLabel, gbc);

            gbc.gridx = 1;
            gbc.insets = new Insets(5, 0, 0, 10);
            gbc.anchor = GridBagConstraints.CENTER;
            formPanel.add(emailLabel, gbc);

            gbc.gridx = 2;
            gbc.insets = new Insets(5, 0, 0, 10);
            gbc.anchor = GridBagConstraints.CENTER;
            formPanel.add(statusLabel, gbc);

            gbc.gridx = 3;
            gbc.insets = new Insets(5, 0, 0, 10);
            gbc.anchor = GridBagConstraints.CENTER;
            JButton changeStatus = new JButton();
            CheckCustomerListener checkCustomerListener = new CheckCustomerListener(frame, customer);
            if (customer.getStatus() == Customer.Status.OK) {
                changeStatus.setText("Block User");
                changeStatus.setActionCommand(CheckCustomerListener.BLOCK_BTN);
            } else {
                changeStatus.setText("Unblock User");
                changeStatus.setActionCommand(CheckCustomerListener.UNBLOCK_BTN);
            }
            changeStatus.addActionListener(checkCustomerListener);
            formPanel.add(changeStatus, gbc);

            gbc.gridx = 4;
            gbc.insets = new Insets(5, 0, 0, 10);
            gbc.anchor = GridBagConstraints.CENTER;
            JButton removeCustomer = new JButton("Remove");
            removeCustomer.setActionCommand(CheckCustomerListener.REMOVE_BTN);
            removeCustomer.addActionListener(checkCustomerListener);
            formPanel.add(removeCustomer, gbc);
            gbc.gridy++;
        }

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
