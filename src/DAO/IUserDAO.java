package DAO;

import Model.Articles.Article.IArticle;
import Model.Users.Admin;
import Model.Users.Customer;
import Model.Users.Manager;
import Model.Users.User;

import java.sql.Date;
import java.util.ArrayList;


public interface IUserDAO {
    User findById(int id);

    User findByUsername(String username);

    ArrayList<User> findAll();

    int add(User User);

    int addCustomer(Customer customer);

    int addManger(Manager manager);

    int addAdmin(Admin admin);

    int removeById(int id);

    int removeByUsername(String username);

    int update(User user, String newName, String newSurname, String newUsername, String newEmail, String newPassword, String newTelephone, Date newDateOfBirth, String newAddress, String newProfession);

    boolean userExists(String username);

    boolean checkCredentials(String username, String password);

    boolean isCustomer(String username);
    boolean isManager(String username);
    boolean isAdmin(String username);

    Customer findCustomerById(int id);
    Manager findManagerById(int id);

    Admin findAdminById(int id);

    Customer findCustomerByUsername(String username);

    Manager findManagerByUsername(String username);

    Admin findAdminByUsername(String username);

    ArrayList<Customer> findAllCustomer();

    ArrayList<Manager> findAllManager();

    ArrayList<Manager> findAllManagerWithoutPointOfSale();

    ArrayList<Customer> findAllCustomerSubscribedToAPointOfSale(int idManager);

    int changeCustomerStatus(Customer customer, String status);

    boolean hasCustomerBoughtArticle(Customer customer, IArticle article);
    ArrayList<User> findAllUnusedUsers();
    boolean isCustomerSubscribed(int idCustomer, String pointOfSaleName);
}