package DAO;

import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import Model.Articles.Service.Service;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;

public interface IArticleDAO {
    IArticle findByName(String name);
    IArticle findById(int id);
    ArrayList<IArticle> findAll();
    int add(IArticle article);
    int removeByName(String name);
    int removeById(int id);
    int removeProductById(int id);
    int removeServiceById(int id);
    int update(IArticle article, String newName, float newPrice, String newDescription, int newIdCategory, int newIdSupplier);
    boolean articleExists(String name);
    boolean isProduct(String name);
    boolean isService(String name);
    IProduct findProductByName(String name);
    Service findServiceByName(String name);
    IProduct findProductById(int id);
    Service findServiceById(int id);
    int addProduct(IProduct product);
    int addService(IArticle service);
    ArrayList<IProduct> findAllProducts();
    void addPhoto(File file, IProduct product) throws SQLException;
    IArticle findLastAddedArticle();
    IProduct findLastAddedProduct();
    ArrayList<IProduct> findAllProductsNotInInventory(int idPointOfSale);
    ArrayList<IProduct> findAllProductsInInventory(int idPointOfSale);
    ArrayList<IArticle> findAllServicesProvidedByAPointOfSale(int idPointOfSale);
    ArrayList<IArticle> findAllServicesNotProvidedByAPointOfSale(int id);
    int addComponent(IProduct product, int idComponent);
}

