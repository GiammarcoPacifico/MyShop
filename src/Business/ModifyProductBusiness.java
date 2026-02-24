package Business;

import DAO.*;
import Model.Articles.Article.Category;
import Model.Articles.Product.IProduct;
import Model.Articles.Supplier;

import javax.swing.*;
import java.io.File;
import java.sql.SQLException;

public class ModifyProductBusiness {

    private String name;
    private float price;
    private String description;
    private String supplierName;
    private String categoryName;
    private File pathname;
    private String oldProductName;

    public ModifyProductBusiness(String name, float price, String description, String supplierName, String categoryName, File pathname, String oldProductName) {

        this.name = name;
        this.price = price;
        this.description = description;
        this.supplierName = supplierName;
        this.categoryName = categoryName;
        this.pathname = pathname;
        this.oldProductName = oldProductName;

    }

    public void execute() {
        ISupplierDAO supplierDAO = SupplierDAO.getInstance();
        Supplier supplier = supplierDAO.findSupplierByName(supplierName);

        ICategoryDAO categoryDAO = CategoryDAO.getInstance();
        Category category = categoryDAO.findByName(categoryName);

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        IProduct product = articleDAO.findProductByName(oldProductName);
        if (articleDAO.update(product, name, price, description, category.getIdCategory(), supplier.getIdSupplier()) == 1) {
            JOptionPane.showMessageDialog(null, "Product Updated");
        } else {
            JOptionPane.showMessageDialog(null, "Product Not Updated");
        }
        try {
            articleDAO.addPhoto(pathname, product);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
