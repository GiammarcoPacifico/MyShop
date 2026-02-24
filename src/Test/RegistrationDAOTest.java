package Test;

import DAO.IRegistrationDAO;
import DAO.RegistrationDAO;
import Model.PointOfSale.Registration;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class RegistrationDAOTest {

    private IRegistrationDAO registrationDAO;
    private Registration registration;
    private int id;
    private ArrayList<Registration> registrations;

    @Before
    public void setup(){
        registrationDAO = RegistrationDAO.getInstance();
    }

    @Test
    public void findByIdTest() {
        id = 16;
        registration = registrationDAO.findById(id);
        Assert.assertEquals(id, registration.getIdRegistration());
    }

    @Test
    public void findAllTest() {
        registrations = registrationDAO.findAll();
        Assert.assertNotNull(registrations.size());
    }

    @Test
    public void findAllRegistrationByCustomerIdTest() {
        id = 19;
        registrations = registrationDAO.findAllRegistrationByCustomerId(id);
        Assert.assertNotNull(registrations.size());
    }

    @Test
    public void findAllRegistrationByPointOfSaleIdTest() {
        id = 5;
        registrations = registrationDAO.findAllRegistrationByPointOfSaleId(id);
        Assert.assertNotNull(registrations.size());
    }

    @Test
    public void addRegistrationTest() {
        Assert.assertEquals(1, registrationDAO.addRegistration(3, 4));
    }

    @Test
    public void removeRegistrationByCustomerIdAndPointOfSaleIdTest() {
        Assert.assertEquals(1, registrationDAO.removeRegistrationByCustomerIdAndPointOFSaleId(3, 4));
    }

}
