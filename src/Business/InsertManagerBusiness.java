package Business;

import DAO.IPointOfSaleDAO;
import DAO.IUserDAO;
import DAO.PointOfSaleDAO;
import DAO.UserDAO;
import Model.PointOfSale.PointOfSale;
import Model.Users.Manager;
import Model.Users.User;

import javax.swing.*;

public class InsertManagerBusiness {

    private String username;

    private float salary;

    public InsertManagerBusiness(String username, float salary) {
        this.username = username;
        this.salary = salary;
    }

    public void execute() {
        IUserDAO userDAO = UserDAO.getInstance();
        User user = userDAO.findByUsername(username);
        Manager manager = new Manager(user.getId(), user.getEmail(), user.getUsername(), user.getPassword(), salary);
        if (userDAO.addManger(manager) == 1) {
            JOptionPane.showMessageDialog(null, "Manager Insered");
        } else {
            JOptionPane.showMessageDialog(null, "Manager Not Insered");
        }
    }
}
