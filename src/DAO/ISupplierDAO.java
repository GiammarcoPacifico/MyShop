package DAO;

import Model.Articles.Supplier;

import java.util.ArrayList;

public interface ISupplierDAO {

    Supplier findSupplierById(int id);
    Supplier findSupplierByName(String name);
    ArrayList<Supplier> findAll();
    int add(Supplier supplier);
    int removeByName(String name);
    int update(Supplier supplier, String newName, String newWeb, String newCity, String newAddress);
    boolean supplierExists(String name);
}
