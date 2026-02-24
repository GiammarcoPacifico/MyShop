package Test;

import Business.FactoryMethod.NotificationFactory;
import DAO.ArticleDAO;
import DAO.IArticleDAO;
import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Articles.Article.IArticle;
import Model.Users.Admin;
import Model.Users.Customer;
import Model.Users.Manager;
import Model.Users.User;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.sql.Date;
import java.util.ArrayList;

public class UserDAOTest {

    private IUserDAO userDAO;
    private IArticleDAO articleDAO;
    private User user;
    private ArrayList<User> users;
    private Customer customer;
    private Manager manager;
    private Admin admin;
    private ArrayList<Customer> customers;
    private ArrayList<Manager> managers;
    private IArticle article;
    private int id;
    private int idArticle;
    private int idCustomer;
    private String name;
    private Date date;
    private String username;

    @Before
    public void setup() {
        userDAO = UserDAO.getInstance();
        articleDAO = ArticleDAO.getInstance();
    }


    @Test
    public void findByIdTest() {
        id = 1;
        user = userDAO.findById(id);
        Assert.assertEquals(id, user.getId());
    }

    @Test
    public void findByUsernameTest() {
        name = "giammu";
        user = userDAO.findByUsername(name);
        Assert.assertEquals(name, user.getUsername());
    }

    @Test
    public void findAllTest() {
        users = userDAO.findAll();
        Assert.assertNotNull( users.size());
    }

    @Test
    public void addTest() {
        date = new Date(1999-10-29);
        user = new User("Francesco", "Celeste", "celestino", "1234", "eifeiw@", "483948", date, "Via", "Sommelier");
        Assert.assertEquals(1, userDAO.add(user));
    }

    @Test
    public void addCustomerTest() {
        id = 5;
        user = userDAO.findById(id);
        customer = new Customer(user.getId(), NotificationFactory.NotificationType.EMAIL, Customer.Status.OK);
        Assert.assertEquals(1, userDAO.addCustomer(customer));
    }

    @Test
    public void addManagerTest() {
        user = userDAO.findById(6);
        manager = new Manager(user.getId(), 200f);
        Assert.assertEquals(1, userDAO.addManger(manager));
    }

    @Test
    public void addAdminTest() {
        user = userDAO.findById(7);
        admin = new Admin(user.getId());
        Assert.assertEquals(1, userDAO.addAdmin(admin));
    }

    @Test
    public void removeByIdTest() {
        id = 1;
        Assert.assertEquals(1, userDAO.removeById(id));
    }

    @Test
    public void removeByIdUsernameTest() {
        name = "giammu";
        Assert.assertEquals(1, userDAO.removeByUsername(name));
    }

    @Test
    public void updateTest() {
        id = 5;
        user = userDAO.findById(id);
        Assert.assertEquals(1, userDAO.update(user, user.getName(), user.getSurname(), "Checco", user.getEmail(), user.getPassword(), user.getTelephone(), user.getDateOfBirth(), user.getAddress(), "Barbone"));
    }

    @Test
    public void userExistsTest() {
        username = "giammu";
        Assert.assertTrue(userDAO.userExists(username));
    }

    @Test
    public void checkCredentialsTest() {
        Assert.assertTrue(userDAO.checkCredentials("giammu", "1234"));
    }

    @Test
    public void isCustomerTest() {
        username = "gianna";
        Assert.assertTrue(userDAO.isCustomer(username));
    }

    @Test
    public void isManagerTest() {
        username = "marcobianchi";
        Assert.assertTrue(userDAO.isManager(username));
    }

    @Test
    public void isAdminTest() {
        username = "giammu";
        Assert.assertTrue(userDAO.isAdmin(username));
    }

    @Test
    public void findCustomerByIdTest() {
        id = 20;
        customer = userDAO.findCustomerById(id);
        Assert.assertEquals(id, customer.getId());
    }

    @Test
    public void findManagerByIdTest() {
        id = 2;
        manager = userDAO.findManagerById(id);
        Assert.assertEquals(id, manager.getId());
    }

    @Test
    public void findAdminByIdTest() {
        id = 1;
        admin = userDAO.findAdminById(id);
        Assert.assertEquals(id, admin.getId());
    }

    @Test
    public void findCustomerByUsernameTest() {
        username = "gianna";
        customer = userDAO.findCustomerByUsername(username);
        Assert.assertEquals(username, customer.getUsername());
    }

    @Test
    public void findManagerByUsernameTest() {
        username = "marcobianchi";
        manager = userDAO.findManagerByUsername(username);
        Assert.assertEquals(username, manager.getUsername());
    }

    @Test
    public void findAdminByUsernameTest() {
        username = "giammu";
        admin = userDAO.findAdminByUsername(username);
        Assert.assertEquals(username, admin.getUsername());
    }

    @Test
    public void findAllCustomerTest() {
        customers = userDAO.findAllCustomer();
        Assert.assertNotNull(customers.size());
    }

    @Test
    public void findAllManagerTest() {
        managers = userDAO.findAllManager();
        Assert.assertNotNull(managers.size());
    }

    @Test
    public void findAllManagerWithoutPointOfSaleTest() {
        managers = userDAO.findAllManagerWithoutPointOfSale();
        Assert.assertNotNull(managers.size());
    }

    @Test
    public void findAllCustomerSubscribedToAPointOfSaleTest() {
        id = 2;
        manager = userDAO.findManagerById(id);
        customers = userDAO.findAllCustomerSubscribedToAPointOfSale(manager.getId());
        Assert.assertTrue(customers.size() != 0);
    }

    @Test
    public void changeCustomerStatusTest() {
        id = 3;
        customer = userDAO.findCustomerById(id);
        Assert.assertEquals(1, userDAO.changeCustomerStatus(customer, String.valueOf(Customer.Status.BLOCKED)));
    }

    @Test
    public void hasCustomerBoughtArticleTest() {
        idArticle = 13;
        article = articleDAO.findById(idArticle);
        idCustomer = 19;
        customer = userDAO.findCustomerById(idCustomer);
        Assert.assertTrue(userDAO.hasCustomerBoughtArticle(customer, article));
    }

    @Test
    public void findAllUnusedUsersTest() {
        users = userDAO.findAllUnusedUsers();
        Assert.assertNotNull(users.size());
    }

}