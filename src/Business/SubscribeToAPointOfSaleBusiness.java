package Business;

import DAO.*;
import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;
import Model.Users.User;

import javax.swing.*;

public class SubscribeToAPointOfSaleBusiness {

    private String pointOfSaleName;

    private Customer customer;
    public SubscribeToAPointOfSaleBusiness(String pointOfSaleName) {
        this.pointOfSaleName = pointOfSaleName;
    }

    public void execute() {

        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        PointOfSale pointOfSale = pointOfSaleDAO.findByName(pointOfSaleName);

        IUserDAO userDAO = UserDAO.getInstance();
        User user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER);

        if (!userDAO.isCustomer(user.getName())) {
            customer = new Customer();
            customer.setId(user.getId());
            userDAO.addCustomer(customer);
        } else {
            customer = (Customer) SessionManager.getSession().get(SessionManager.LOGGED_USER);
        }

        IRegistrationDAO registrationDAO = RegistrationDAO.getInstance();
        if (registrationDAO.addRegistration(customer.getId(), pointOfSale.getId()) == 1) {
            JOptionPane.showMessageDialog(null, "Registration Done");
            JOptionPane.showMessageDialog(null, "Please re-log to the system!");
        } else {
            JOptionPane.showMessageDialog(null, "Registration Failed");
        }

    }
}
