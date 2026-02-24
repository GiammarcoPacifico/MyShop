package View.Listener;

import Business.InsertProductBusiness;
import Business.ModifyProductBusiness;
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
import java.io.File;
import java.util.ArrayList;

public class ModifyProductListener implements ActionListener {

    public static final String SELECTFILE_BTN = "selectfile_btn";

    public final static String MODIFYPRODUCT_BTN = "modifyproduct_btn";
    private final MainFrame frame;

    private File pathname;
    private JTextField name;
    private JTextField price;
    private JTextArea description;
    private JComboBox categoryBox;
    private JComboBox supplierBox;

    private JLabel pathnameLabel;

    private String oldProductName;

    public ModifyProductListener(MainFrame frame, JTextField nameField, JTextField priceField, JTextArea descriptionArea, JComboBox categoryProductBox, JComboBox supplierBox, JLabel pathnameLabel, String productName) {
        this.frame = frame;
        this.name = nameField;
        this.price = priceField;
        this.description = descriptionArea;
        this.categoryBox = categoryProductBox;
        this.supplierBox = supplierBox;
        this.pathnameLabel = pathnameLabel;
        this.oldProductName = productName;
        fillCategoryBox();
        fillSupplierBox();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (SELECTFILE_BTN.equals(action)){
            JFileChooser fileChooser = new JFileChooser();
            int response = fileChooser.showOpenDialog(null);
            if (response == JFileChooser.APPROVE_OPTION) {
                pathname = new File(fileChooser.getSelectedFile().getAbsolutePath());
                System.out.println(pathname);
                pathnameLabel.setText(pathname.getAbsoluteFile().getName());
            }
        } else if (MODIFYPRODUCT_BTN.equals(action)){
            String name = this.name.getText();
            String description = this.description.getText();
            String supplierName = (String) supplierBox.getSelectedItem();
            String categoryName = (String) categoryBox.getSelectedItem();
            try {
                float price = Float.parseFloat(this.price.getText());

                ModifyProductBusiness modifyProductBusiness = new ModifyProductBusiness(name, price, description, supplierName, categoryName, pathname, oldProductName);
                modifyProductBusiness.execute();
                frame.showModifyCatalogArticle();
            } catch (NumberFormatException numberFormatException) {
                JOptionPane.showMessageDialog(null, "Price input not valid");
                System.out.println("Input not valid");
            }
        }

    }

    public void fillCategoryBox() {
        ICategoryDAO categoryDAO = CategoryDAO.getInstance();
        ArrayList<Category> categoriesList = categoryDAO.findAllCategoriesForProduct();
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
}
