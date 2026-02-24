package Business;

import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Users.Admin;
import Model.Users.Customer;
import Model.Users.Manager;
import Model.Users.User;


public class UserBusiness {

    private static UserBusiness instance;

    public static synchronized UserBusiness getInstance() {
        if (instance == null) {
            instance = new UserBusiness();
        }
        return instance;
    }

    public LoginResult login(String username, String password) {
        IUserDAO userDAO = UserDAO.getInstance();

        LoginResult result = new LoginResult();

        boolean userExist = userDAO.userExists(username);
        if (!userExist) {
            result.setResult(LoginResult.Result.USER_DOES_NOT_EXIST);
            result.setMessage("This username does not exists");
            return result;
        }

        boolean credentialsOk = userDAO.checkCredentials(username, password);
        if (!credentialsOk) {
            result.setResult(LoginResult.Result.WRONG_PASSWORD);
            result.setMessage("The password is wrong");
            return result;
        }

        boolean isCustomer = userDAO.isCustomer(username);
        boolean isManager = userDAO.isManager(username);
        boolean isAdmin = userDAO.isAdmin(username);

        if (isCustomer) {
            Customer customer = userDAO.findCustomerByUsername(username);
            if (customer.getStatus() == Customer.Status.BLOCKED) {
                result.setResult(LoginResult.Result.USER_BLOCKED);
                result.setMessage("Access denied because your account is blocked!");
                return result;
            } else if (customer.getStatus() == Customer.Status.REMOVED) {
                result.setResult(LoginResult.Result.USER_BLOCKED);
                result.setMessage("Access denied because your account is removed!");
                return result;
            }

            SessionManager.getSession().put(SessionManager.LOGGED_USER, customer);
            result.setMessage("Welcome " + customer.getUsername() + "! <CUSTOMER>");

            ShoppingCart shoppingCart = ShoppingCart.getInstance();

        } else if (isManager) {
            Manager manager = userDAO.findManagerByUsername(username);
            SessionManager.getSession().put(SessionManager.LOGGED_USER, manager);
            result.setMessage("Welcome " + manager.getUsername() + "! <MANAGER>");
        } else if (isAdmin) {
            Admin admin = userDAO.findAdminByUsername(username);
            SessionManager.getSession().put(SessionManager.LOGGED_USER, admin);
            result.setMessage("Welcome "+ admin.getUsername() + "! <ADMIN>");
        } else {
            User user = userDAO.findByUsername(username);
            SessionManager.getSession().put(SessionManager.LOGGED_USER, user);
            result.setMessage("Welcome "+ user.getUsername() + "! <GUEST>");
        }

        result.setResult(LoginResult.Result.LOGIN_OK);

        return result;
    }

}
