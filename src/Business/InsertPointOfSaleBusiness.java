package Business;

import DAO.IPointOfSaleDAO;
import DAO.IUserDAO;
import DAO.PointOfSaleDAO;
import DAO.UserDAO;
import Model.PointOfSale.PointOfSale;
import Model.Users.Manager;

import javax.swing.*;

public class InsertPointOfSaleBusiness {

    private String name;

    private String city;

    private String address;

    private String usernameManager;

    public InsertPointOfSaleBusiness(String name, String city, String address, String usernameManager) {
        this.name = name;
        this.city = city;
        this.address = address;
        this.usernameManager = usernameManager;
    }

    public void execute() {
        IUserDAO userDAO = UserDAO.getInstance();
        Manager manager = userDAO.findManagerByUsername(usernameManager);

        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        if (pointOfSaleDAO.add(new PointOfSale(name, city, address, manager)) == 1) {
            JOptionPane.showMessageDialog(null, "Point Of Sale Insered");
        } else {
            JOptionPane.showMessageDialog(null, "Point Of Sale Not Insered");
        }
    }
}
