package Test;

import DAO.ISupplierDAO;
import DAO.SupplierDAO;
import Model.Articles.Supplier;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class SupplierDAOTest {

    private ISupplierDAO supplierDAO;

    private Supplier supplier;

    private ArrayList<Supplier> suppliers;

    private int id;

    private String name;

    @Before
    public  void setup() {
        supplierDAO = SupplierDAO.getInstance();
    }

    @Test
    public void findSupplierByIdTest() {
        id = 4;
        supplier = supplierDAO.findSupplierById(id);
        Assert.assertEquals(id, supplier.getIdSupplier());
    }

    @Test
    public void findSupplierByNameTest() {
        name = "Supplier A";
        supplier = supplierDAO.findSupplierByName(name);
        Assert.assertEquals(name, supplier.getName());
    }

    @Test
    public void findAllTest() {
        suppliers = supplierDAO.findAll();
        Assert.assertNotNull(suppliers.size());
    }

    @Test
    public void addTest() {
        supplier = new Supplier("Supplier Z", "https://supplierz.com", "Torino", "Via Mario Rossi");
        Assert.assertEquals(1, supplierDAO.add(supplier));
    }

    @Test
    public void removeByNameTest() {
        name = "Supplier Z";
        Assert.assertEquals(1, supplierDAO.removeByName(name));
    }

    @Test
    public void updateTest() {
        id = 4;
        supplier = supplierDAO.findSupplierById(id);
        Assert.assertEquals(1, supplierDAO.update(supplier, supplier.getName(), supplier.getWeb(), "Roma", supplier.getAddress()));
    }

    @Test
    public void supplierExistsTest() {
        name = "Supplier A";
        Assert.assertTrue(supplierDAO.supplierExists(name));
    }

}
