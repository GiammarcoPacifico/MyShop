package DAO;

import Model.PointOfSale.Registration;

import java.util.ArrayList;

public interface IRegistrationDAO {

    Registration findById(int id);

    ArrayList<Registration> findAll();

    ArrayList<Registration> findAllRegistrationByCustomerId(int idCustomer);

    ArrayList<Registration> findAllRegistrationByPointOfSaleId(int idPointOfSale);

    int addRegistration(int idCustomer, int idPointOfSale);

    int removeRegistrationByCustomerIdAndPointOFSaleId(int idCustomer, int idPointOfSale);
}
