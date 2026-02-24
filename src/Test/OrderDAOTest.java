package Test;

import DAO.IOrderDAO;
import DAO.IUserDAO;
import DAO.OrderDAO;
import DAO.UserDAO;
import Model.Order;
import Model.Users.Customer;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class OrderDAOTest {

    private IOrderDAO orderDAO;
    private IUserDAO userDAO;

    private Order order;

    private Customer customer;

    private ArrayList<Order> orders;

    private int id;

    @Before
    public void setup() {
        orderDAO = OrderDAO.getInstance();
        userDAO = UserDAO.getInstance();
    }

    @Test
    public void findByIdTest() {
        id = 10;
        order = orderDAO.findById(id);
        Assert.assertNotNull(order);
    }

    @Test
    public void findAllTest() {
        orders = orderDAO.findAll();
        Assert.assertNotNull(orders);
    }

    @Test
    public void findLastOrderByCustomerTest() {
        id = 19;
        customer = userDAO.findCustomerById(id);
        order = orderDAO.findLastOrderByCustomer(customer);
        Assert.assertNotNull(order);
    }

    @Test
    public void addOrderTest() {
        id = 3;
        customer = userDAO.findCustomerById(id);
        Assert.assertEquals(1, orderDAO.addOrder(customer));
    }

    @Test
    public void findAllByCustomerIdTest() {
        id = 19;
        customer = userDAO.findCustomerById(id);
        orders = orderDAO.findAllByCustomer(customer);
        Assert.assertNotNull(orders);
    }

}
