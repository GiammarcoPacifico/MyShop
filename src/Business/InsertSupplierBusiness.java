package Business;

import DAO.ISupplierDAO;
import DAO.SupplierDAO;
import Model.Articles.Supplier;

import javax.swing.*;

public class InsertSupplierBusiness {
    private String name;
    private String web;
    private String city;
    private String address;

    public InsertSupplierBusiness(String name, String web, String city, String address) {
        this.name = name;
        this.web = web;
        this.city = city;
        this.address = address;
    }

    public void confirm(){
        ISupplierDAO supplierDAO = SupplierDAO.getInstance();
        name = name.substring(0, 1).toUpperCase() + name.substring(1);
        city = city.substring(0, 1).toUpperCase() + city.substring(1);
        if (supplierDAO.add(new Supplier(name, web, city, address)) == 1) {
            JOptionPane.showMessageDialog(null, "Supplier Insered");
        } else {
            JOptionPane.showMessageDialog(null, "Supplier Not Insered");
        }
    }
}

