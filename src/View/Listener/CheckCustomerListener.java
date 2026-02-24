package View.Listener;

import Business.CheckCustomerBusiness;
import Model.Users.Customer;
import Model.Users.Manager;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CheckCustomerListener implements ActionListener {

    private final MainFrame frame;

    private Customer customer;

    private Manager manager;

    public final static String BLOCK_BTN = "block_btn";

    public final static String UNBLOCK_BTN = "unblock_btn";

    public static final String REMOVE_BTN = "remove_btn";

    public CheckCustomerListener(MainFrame frame, Customer customer) {
        this.frame = frame;
        this.customer = customer;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();

        if (BLOCK_BTN.equals(action)) {
            CheckCustomerBusiness CheckCustomerBusiness = new CheckCustomerBusiness(customer, Customer.Status.BLOCKED);
            CheckCustomerBusiness.execute();
            JOptionPane.showMessageDialog(null, "User blocked!");
            frame.checkCustomers();
        } else if (UNBLOCK_BTN.equals(action)) {
            CheckCustomerBusiness CheckCustomerBusiness = new CheckCustomerBusiness(customer, Customer.Status.OK);
            CheckCustomerBusiness.execute();
            JOptionPane.showMessageDialog(null, "User unblocked!");
            frame.checkCustomers();
        } else if (REMOVE_BTN.equals(action)) {
            CheckCustomerBusiness CheckCustomerBusiness = new CheckCustomerBusiness(customer, Customer.Status.REMOVED);
            CheckCustomerBusiness.execute();
            JOptionPane.showMessageDialog(null, "User removed!");
            frame.checkCustomers();
        }

    }
}
