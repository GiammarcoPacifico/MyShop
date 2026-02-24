package Business;

import DAO.*;
import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;
import Model.Users.Manager;

public class CheckCustomerBusiness {

    private Customer customer;

    private Customer.Status status;

    public CheckCustomerBusiness(Customer customer, Customer.Status status) {
        this.customer = customer;
        this.status = status;
    }

    public void execute() {
        IUserDAO userDAO = UserDAO.getInstance();
        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        IRegistrationDAO registrationDAO = RegistrationDAO.getInstance();

        if (status == Customer.Status.REMOVED) {
            userDAO.changeCustomerStatus(customer, status.toString());
            Manager manager = (Manager) SessionManager.getSession().get(SessionManager.LOGGED_USER);
            PointOfSale pointOfSale = pointOfSaleDAO.findByManagerId(manager.getId());
            registrationDAO.removeRegistrationByCustomerIdAndPointOFSaleId(customer.getId(), pointOfSale.getId());
        } else {
            System.out.println(status.toString());
            userDAO.changeCustomerStatus(customer, status.toString());
        }

    }
}
