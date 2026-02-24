package View.Listener;

import Business.InsertServiceBusiness;
import Business.ModifyServiceBusiness;
import DAO.CategoryDAO;
import DAO.ICategoryDAO;
import DAO.ISupplierDAO;
import DAO.SupplierDAO;
import Model.Articles.Article.Category;
import Model.Articles.Supplier;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ModifyServiceListener implements ActionListener {

    public static final String MODIFYSERVICE_BTN = "modifyservice_btn";
    private final MainFrame frame;
    private JTextField name;
    private JTextField price;
    private JTextArea description;
    private JComboBox categoryBox;
    private JComboBox supplierBox;
    private String oldServiceName;

    public ModifyServiceListener(MainFrame frame, JTextField nameField, JTextField priceField, JTextArea descriptionArea, JComboBox categoryBox, JComboBox supplierBox, String serviceName) {
        this.frame = frame;
        this.name = nameField;
        this.price = priceField;
        this.description = descriptionArea;
        this.categoryBox = categoryBox;
        this.supplierBox = supplierBox;
        this.oldServiceName = serviceName;
        fillCategoryBox();
        fillSupplierBox();
    }

    public void fillCategoryBox() {
        ICategoryDAO categoryDAO = CategoryDAO.getInstance();
        ArrayList<Category> categoriesList = categoryDAO.findAllCategoriesForService();
        categoryBox.removeAllItems();
        if (categoriesList.size() == 0) {
            categoryBox.addItem("No Category Available");
        } else {
            for (Category category: categoriesList) {
                categoryBox.addItem(category.getName());
            }
        }
    }

    private void fillSupplierBox() {
        ISupplierDAO supplierDAO = SupplierDAO.getInstance();
        ArrayList<Supplier> suppliersList = supplierDAO.findAll();
        supplierBox.removeAllItems();
        if (suppliersList.size() == 0) {
            supplierBox.addItem("No Supplier Available");
        } else {
            for (Supplier supplier: suppliersList) {
                supplierBox.addItem(supplier.getName());
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (MODIFYSERVICE_BTN.equals(action)) {
            String name = this.name.getText();
            String description = this.description.getText();
            String supplierName = (String) supplierBox.getSelectedItem();
            String categoryName = (String) categoryBox.getSelectedItem();
            try {
                float price = Float.parseFloat(this.price.getText());
                ModifyServiceBusiness modifyServiceBusiness = new ModifyServiceBusiness(name, price, description, supplierName, categoryName, oldServiceName);
                modifyServiceBusiness.execute();
                frame.showModifyCatalogArticle();
            } catch (NumberFormatException numberFormatException) {
                JOptionPane.showMessageDialog(null, "Price input not valid");
                System.out.println("Input not valid");
            }
        }
    }
}
