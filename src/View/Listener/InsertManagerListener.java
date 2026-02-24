package View.Listener;

import Business.InsertManagerBusiness;
import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Users.Manager;
import Model.Users.User;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class InsertManagerListener implements ActionListener {
    private MainFrame frame;
    private JTextField salary;
    private JComboBox jComboBox;
    public final static String SELECTUSER_BTN = "selectuser_btn";
    public final static String CONFIRM_BTN = "confirm_btn";

    public InsertManagerListener(MainFrame frame, JTextField salary, JComboBox jComboBox) {
        this.frame = frame;
        this.salary = salary;
        this.jComboBox = jComboBox;
        fillComboBox();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        IUserDAO userDAO = UserDAO.getInstance();
        String action = e.getActionCommand();
        if (SELECTUSER_BTN.equals(action)) {
            ArrayList<User> usersList = userDAO.findAllUnusedUsers();
            jComboBox.removeAllItems();
            salary.setText("");
            if (usersList.size() == 0) {
                jComboBox.addItem("No User Available");
            } else {
                for (User user : usersList) {
                    jComboBox.addItem(user.getUsername());
                }
            }
        } else if (CONFIRM_BTN.equals(action)) {
            try {
                Float salary = Float.parseFloat(this.salary.getText());
                String username = (String) jComboBox.getSelectedItem();
                InsertManagerBusiness insertManagerBusiness = new InsertManagerBusiness(username, salary);
                insertManagerBusiness.execute();
                fillComboBox();
            } catch (NumberFormatException numberFormatException) {
                JOptionPane.showMessageDialog(null, "Manager not insered; Input not valid");
            }
        }
    }

    private void fillComboBox() {
        IUserDAO userDAO = UserDAO.getInstance();
        ArrayList<User> usersList = userDAO.findAllUnusedUsers();
        jComboBox.removeAllItems();
        if (usersList.size() == 0) {
            jComboBox.addItem("No User Available");
        } else {
            for (User user : usersList) {
                jComboBox.addItem(user.getUsername());
            }
        }
    }
}
