package Business;

import Business.AbstractFactory.AbstractFactory;
import Business.AbstractFactory.FactoryProvider;
import DAO.*;
import Model.Articles.Article.Category;
import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import Model.Articles.Supplier;

import javax.swing.*;
import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;

public class InsertCompositeBusiness {

    private String name;
    private float price;
    private String description;
    private String supplierName;
    private String categoryName;
    private File pathname;
    private ArrayList<Integer> idComponents;
    private AbstractFactory factory;

    public InsertCompositeBusiness(String name, float price, String description, String supplierName, String categoryName, File pathname, ArrayList<Integer> idComponents) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.supplierName = supplierName;
        this.categoryName = categoryName;
        this.pathname = pathname;
        this.idComponents = idComponents;
        factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.PRODUCT);
    }

    public void execute() {
        ISupplierDAO supplierDAO = SupplierDAO.getInstance();
        Supplier supplier = supplierDAO.findSupplierByName(supplierName);

        ICategoryDAO categoryDAO = CategoryDAO.getInstance();
        Category category = categoryDAO.findByName(categoryName);

        IArticle article = factory.makeArticle();
        article.setName(name);
        article.setPrice(price);
        article.setDescription(description);
        article.setSupplier(supplier);
        article.setCategory(category);

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        articleDAO.add(article);

        IProduct product = articleDAO.findLastAddedProduct();
        if (articleDAO.addProduct(product) == 1) {
            JOptionPane.showMessageDialog(null, "Product Insered");
            for (Integer idComponent: idComponents) {
                articleDAO.addComponent(product, idComponent);
            }
        } else {
            JOptionPane.showMessageDialog(null, "Product Not Insered");
        }
        try {
            System.out.println("A");
            System.out.println(pathname);
            articleDAO.addPhoto(pathname, product);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
