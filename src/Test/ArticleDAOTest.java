package Test;

import Business.AbstractFactory.AbstractFactory;
import DAO.*;
import Model.Articles.Article.Article;
import Model.Articles.Article.Category;
import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import Model.Articles.Supplier;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;

public class ArticleDAOTest {

    private IArticleDAO articleDAO;
    private ICategoryDAO categoryDAO;
    private ISupplierDAO supplierDAO;
    private AbstractFactory factory;
    private IArticle article;
    private IProduct product;
    private Supplier supplier;
    private Category category;
    private ArrayList<IArticle> articles;
    private ArrayList<IProduct> products;
    private int id;
    private String name;

    private String description;

    @Before
    public void setup() {
        articleDAO = ArticleDAO.getInstance();
        categoryDAO = CategoryDAO.getInstance();
        supplierDAO = SupplierDAO.getInstance();
    }

    @Test
    public void findByNameTest() {
        name = "Vaso A";
        article = articleDAO.findByName(name);
        Assert.assertEquals(name, article.getName());
    }

    @Test
    public void findByIdTest() {
        id = 13;
        article = articleDAO.findById(id);
        Assert.assertEquals(id, article.getIdArticle());
    }

    @Test
    public void findAllTest() {
        articles = articleDAO.findAll();
        Assert.assertNotNull(articles);
    }

    @Test
    public void removeByName() {
        name = "Scaffale A";
        article = articleDAO.findByName(name);
        if(articleDAO.isProduct(article.getName())){
            articleDAO.removeProductById(article.getIdArticle());
            Assert.assertEquals(1, articleDAO.removeByName(name));
        } else {
            articleDAO.removeServiceById(article.getIdArticle());
            Assert.assertEquals(1, articleDAO.removeByName(name));
        }
    }

    @Test
    public void removeById() {
        id = 13;
        Assert.assertEquals(1, articleDAO.removeById(id));
    }

    @Test
    public void removeProductById() {
        id = 13;
        Assert.assertEquals(1, articleDAO.removeProductById(id));
    }

    @Test
    public void removeServiceById() {
        id = 14;
        Assert.assertEquals(1, articleDAO.removeServiceById(id));
    }

    @Test
    public void updateTest() {
        name = "Scaffale A";
        article = articleDAO.findByName(name);
        description = "Molto bello";
        Assert.assertEquals(1, articleDAO.update(article, article.getName(), article.getPrice(), description, article.getCategory().getIdCategory(), article.getSupplier().getIdSupplier()));
    }

    @Test
    public void articleExistsTest() {
        name = "Scaffale A";
        Assert.assertTrue(articleDAO.articleExists(name));
    }

    @Test
    public void isProductTest() {
        name = "Scaffale A";
        Assert.assertTrue(articleDAO.isProduct(name));
    }

    @Test
    public void isServiceTest() {
        name = "Consegna rapida";
        Assert.assertTrue(articleDAO.isService(name));
    }

    @Test
    public void findProductByNameTest() {
        name = "Vaso A";
        product = articleDAO.findProductByName(name);
        Assert.assertEquals(name, product.getName());
    }

    @Test
    public void findServiceByNameTest() {
        name = "Montaggio";
        article = articleDAO.findServiceByName(name);
        Assert.assertEquals(name, article.getName());
    }

    @Test
    public void findProductByIdTest() {
        id = 13;
        product = articleDAO.findProductById(id);
        Assert.assertEquals(id, product.getIdArticle());
    }

    @Test
    public void findServiceByIdTest() {
        id = 14;
        article = articleDAO.findServiceById(id);
        Assert.assertEquals(id, article.getIdArticle());
    }

    @Test
    public void addArticleTest() {
        supplier = supplierDAO.findSupplierByName("Supplier A");
        category = categoryDAO.findByName("Ufficio");

        article = new Article();
        article.setName("Ventilatore A");
        article.setPrice(59.99f);
        article.setDescription("Un ventilatore");
        article.setSupplier(supplier);
        article.setCategory(category);
        Assert.assertEquals(1, articleDAO.add(article));
    }

    @Test
    public void addProductTest() {
        product = (IProduct) articleDAO.findByName("Vaso A");
        Assert.assertEquals(1, articleDAO.addProduct(product));
    }

    @Test
    public void addServiceTest() {
        article = articleDAO.findByName("Montaggio");
        Assert.assertEquals(1, articleDAO.addService(article));
    }

    @Test
    public void findAllProductsTest() {
        products = articleDAO.findAllProducts();
        Assert.assertNotNull(products);
    }

    @Test
    public void addFotoTest() throws SQLException {
        String pathname = ".idea/resources/pepe.png";
        File file = new File(pathname);
        System.out.println(file);
        product = articleDAO.findProductByName("Vaso A");
        System.out.println(product);
        articleDAO.addPhoto(file, product);
    }

    @Test
    public void findLastAddedArticleTest() {
        article = articleDAO.findLastAddedArticle();
        Assert.assertNotNull(article);
    }

    @Test
    public void findLastAddedProductTest() {
        product = articleDAO.findLastAddedProduct();
        Assert.assertNotNull(product);
    }
}

