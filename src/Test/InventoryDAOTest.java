package Test;

import DAO.*;
import Model.Articles.Product.IProduct;
import Model.PointOfSale.Inventory;
import Model.PointOfSale.PointOfSale;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class InventoryDAOTest {

    private IInventoryDAO inventoryDAO;
    private IPointOfSaleDAO pointOfSaleDAO;
    private IArticleDAO articleDAO;
    private Inventory inventory;
    private ArrayList<Inventory> inventories;
    private PointOfSale pointOfSale;
    private IProduct product;
    private int id;

    @Before
    public void setup(){
        inventoryDAO = InventoryDAO.getInstance();
        pointOfSaleDAO = PointOfSaleDAO.getInstance();
        articleDAO = ArticleDAO.getInstance();
    }


    @Test
    public void findInventoryByIdTest() {
        id = 13;
        inventory = inventoryDAO.findInventoryById(id);
        Assert.assertEquals(id, inventory.getIdInventory());
    }

    @Test
    public void findAllTest() {
        inventories = inventoryDAO.findAll();
        Assert.assertNotNull(inventories);
    }

    @Test
    public void addTest() {
        id = 5;
        pointOfSale = pointOfSaleDAO.findById(3); //Tutto giardinaggio

        id = 13;
        product = articleDAO.findProductById(13); //Vaso A
        System.out.println(product);

        inventory = new Inventory(2, pointOfSale, product, "A", 2);
        Assert.assertEquals(1, inventoryDAO.add(inventory));
    }

    @Test
    public void removeByIdTest(){
        Assert.assertEquals(1, inventoryDAO.removeByIdInventory(15));
    }

    @Test
    public void inventoryExistTest() {
        id = 13;
        Assert.assertTrue(inventoryDAO.inventoryExists(id));
    }

    @Test
    public void findAllInvetoriesByIdPOSTest() {
        id = 6;
        inventories = inventoryDAO.findAllInvetoriesByIdPOS(id);
        Assert.assertNotNull(inventories);
    }

}
