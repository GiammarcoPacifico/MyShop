package View.Listener;

import Business.InsertSupplierBusiness;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InsertSupplierListener implements ActionListener {
    private final MainFrame frame;
    private JTextField name;
    private JTextField web;
    private JTextField city;
    private JTextField address;
    public static final String INSERTSUPPLIER_BTN = "insertsupplier_btn";

    public InsertSupplierListener(MainFrame frame, JTextField name, JTextField web, JTextField city, JTextField address){
        this.frame = frame;
        this.name = name;
        this.web = web;
        this.city = city;
        this.address = address;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (INSERTSUPPLIER_BTN.equals(action)){
            String name = this.name.getText();
            String web = this.web.getText();
            String city = this.city.getText();
            String address = this.address.getText();
            InsertSupplierBusiness insertSupplierBusiness = new InsertSupplierBusiness(name, web, city, address);
            insertSupplierBusiness.confirm();
        }
        name.setText("");
        web.setText("");
        city.setText("");
        address.setText("");
    }
}
