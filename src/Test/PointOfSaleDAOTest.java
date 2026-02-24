package Test;

import DAO.IPointOfSaleDAO;
import DAO.IUserDAO;
import DAO.PointOfSaleDAO;
import DAO.UserDAO;
import Model.PointOfSale.PointOfSale;
import Model.Users.Manager;
import Model.Users.User;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class PointOfSaleDAOTest {

    private IPointOfSaleDAO pointOfSaleDAO;
    private IUserDAO userDAO;
    private PointOfSale pointOfSale;
    private ArrayList<PointOfSale> pointOfSales;
    private User user;
    private Manager manager;
    private int id;
    private String name;

    @Before
    public void setup(){
        pointOfSaleDAO = PointOfSaleDAO.getInstance();
        userDAO = UserDAO.getInstance();
    }

    @Test
    public void findByIdTest() {
        id = 5;
        pointOfSale = pointOfSaleDAO.findById(id);
        Assert.assertEquals(id, pointOfSale.getId());
    }

    @Test
    public void findByNameTest() {
        name = "Tutto giardinaggio";
        pointOfSale = pointOfSaleDAO.findByName(name);
        Assert.assertEquals(name, pointOfSale.getName());
    }

    @Test
    public void findAllTest() {
        pointOfSales = pointOfSaleDAO.findAll();
        Assert.assertNotNull(pointOfSales);
    }

    @Test
    public void addTest() {
        id = 2;
        manager = userDAO.findManagerById(id);
        pointOfSale = new PointOfSale("Magellano", "Lecce", "Via", manager);
        Assert.assertEquals(1, pointOfSaleDAO.add(pointOfSale));
    }

    @Test
    public void findByManagerIdTest() {
        id = 2;
        manager = userDAO.findManagerById(id);
        pointOfSale = pointOfSaleDAO.findByManagerId(manager.getId());
        Assert.assertNotNull(pointOfSale.getName());
    }

    @Test
    public void findAllNotSubscribedPointOfSaleTest() {
        id = 24;
        user = userDAO.findById(id);
        pointOfSales = pointOfSaleDAO.findAllNotSubscribedPointOfSale(user);
        Assert.assertNotNull(pointOfSales.size());
    }

}
