package Business;

import Business.AbstractFactory.AbstractFactory;
import Business.AbstractFactory.FactoryProvider;
import DAO.*;
import Model.Articles.Article.Category;
import Model.Articles.Article.IArticle;
import Model.Articles.Service.Service;
import Model.Articles.Supplier;

import javax.swing.*;

public class ModifyServiceBusiness {
    private String name;
    private float price;
    private String description;
    private String supplierName;
    private String categoryName;
    private AbstractFactory factory;

    private String oldServiceName;

    public ModifyServiceBusiness(String name, float price, String description, String supplierName, String categoryName, String serviceName) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.supplierName = supplierName;
        this.categoryName = categoryName;
        this.oldServiceName = serviceName;
        factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.SERVICE);
    }


    public void execute() {
        ISupplierDAO supplierDAO = SupplierDAO.getInstance();
        Supplier supplier = supplierDAO.findSupplierByName(supplierName);

        ICategoryDAO categoryDAO = CategoryDAO.getInstance();
        Category category = categoryDAO.findByName(categoryName);

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        Service service = articleDAO.findServiceByName(oldServiceName);
        if (articleDAO.update(service, name, price, description, category.getIdCategory(), supplier.getIdSupplier()) == 1) {
            JOptionPane.showMessageDialog(null, "Service Updated");
        } else {
            JOptionPane.showMessageDialog(null, "Service Not Updated");
        }

    }
}
