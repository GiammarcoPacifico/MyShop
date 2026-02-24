package Business;

import Business.AbstractFactory.AbstractFactory;
import Business.AbstractFactory.FactoryProvider;
import DAO.*;
import Model.Articles.Article.Category;
import Model.Articles.Article.IArticle;
import Model.Articles.Supplier;

import javax.swing.*;

public class InsertServiceBusiness {
    private String name;
    private float price;
    private String description;
    private String supplierName;
    private String categoryName;
    private AbstractFactory factory;

    public InsertServiceBusiness(String name, float price, String description, String supplierName, String categoryName) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.supplierName = supplierName;
        this.categoryName = categoryName;
        factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.SERVICE);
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

        IArticle service = articleDAO.findLastAddedArticle();
        if (articleDAO.addService(service) == 1) {
            JOptionPane.showMessageDialog(null, "Service Insered");
        } else {
            JOptionPane.showMessageDialog(null, "Service Not Insered");
        }
    }
}
