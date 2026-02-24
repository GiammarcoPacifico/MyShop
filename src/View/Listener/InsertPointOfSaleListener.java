package View.Listener;

import Business.InsertPointOfSaleBusiness;
import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Users.Manager;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class InsertPointOfSaleListener implements ActionListener {
    private MainFrame frame;
    private JTextField name;
    private JTextField city;
    private JTextField address;
    private JComboBox managerBox;
    public final static String SELECTMANAGER_BTN = "selectmanager_btn";
    public final static String CONFIRM_BTN = "confirm_btn";

    public InsertPointOfSaleListener(MainFrame frame, JTextField name, JTextField city, JTextField address, JComboBox managerBox) {
        this.frame = frame;
        this.name = name;
        this.city = city;
        this.address = address;
        this.managerBox = managerBox;
        fillComboBox();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (SELECTMANAGER_BTN.equals(action)){
            name.setText("");
            city.setText("");
            address.setText("");
        } else if (CONFIRM_BTN.equals(action)) {
            String name = this.name.getText();
            String city = this.city.getText();
            String address = this.address.getText();
            String usernameManager = (String) managerBox.getSelectedItem();

            InsertPointOfSaleBusiness insertPointOfSaleBusiness = new InsertPointOfSaleBusiness(name, city, address, usernameManager);
            insertPointOfSaleBusiness.execute();

            fillComboBox();
        }
    }

    public void fillComboBox() {
        IUserDAO userDAO = UserDAO.getInstance();
        ArrayList<Manager> managersList = userDAO.findAllManagerWithoutPointOfSale();
        managerBox.removeAllItems();
        if (managersList.size() == 0) {
            managerBox.addItem("No Manager available");
        } else {
            for (Manager manager: managersList) {
                managerBox.addItem(manager.getUsername());
            }
        }
    }
}
