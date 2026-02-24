package DAO;

import Business.AbstractFactory.AbstractFactory;
import Business.AbstractFactory.FactoryProvider;
import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Article.Article;
import Model.Articles.Article.Category;
import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import Model.Articles.Product.Product;
import Model.Articles.Service.Service;
import Model.Articles.Supplier;

import java.io.File;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ArticleDAO implements IArticleDAO {
    private static ArticleDAO instance = new ArticleDAO();
    private IArticle article;

    private IProduct product;

    private static IDbConnection conn;
    private static ResultSet rs;

    protected AbstractFactory factory;

    private ArticleDAO() {
        article = null;
        conn = null;
        rs = null;
    }

    public static ArticleDAO getInstance() { return instance; }

    @Override
    public IArticle findByName(String name) {
        conn = DbConnection.getInstance();
        String sql = "SELECT * FROM Article WHERE Name = '" + name + "';";
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                article = new Article();
                article.setIdArticle(rs.getInt("IdArticle"));
                article.setName(rs.getString("Name"));
                article.setPrice(rs.getFloat("Price"));
                article.setDescription(rs.getString("Description"));
                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                article.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                article.setSupplier(supplier);
                return article;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public IArticle findById(int id) {
        conn = DbConnection.getInstance();
        String sql = "SELECT * FROM Article WHERE IdArticle = '" + id + "';";
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                article = new Article();
                article.setIdArticle(rs.getInt("IdArticle"));
                article.setName(rs.getString("Name"));
                article.setPrice(rs.getFloat("Price"));
                article.setDescription(rs.getString("Description"));
                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                article.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                article.setSupplier(supplier);

                return article;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public ArrayList<IArticle> findAll() {
        conn = DbConnection.getInstance();
        rs = conn.executeQuery("SELECT * FROM Article;");
        ArrayList<IArticle> articles = new ArrayList<>();
        try {
            while (rs.next()) {
                article = new Article();
                article.setIdArticle(rs.getInt("IdArticle"));
                article.setName(rs.getString("Name"));
                article.setPrice(rs.getFloat("Price"));
                article.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                article.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                article.setSupplier(supplier);

                articles.add(article);
            }
            return articles;
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public int add(IArticle article) {
        String sql = "INSERT INTO Article (Name, Price, Description, idCategory, idSupplier) VALUES ('" + article.getName() + "','" + article.getPrice() + "','" + article.getDescription() + "','" + article.getCategory().getIdCategory() + "','" + article.getSupplier().getIdSupplier() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeByName(String name) {
        String sql = "DELETE FROM Article WHERE idArticle = '" + name + "';";

        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeById(int id) {
        String sql = "DELETE FROM article WHERE idArticle = '" + id + "';";

        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeProductById(int id) {
        String sql = "DELETE FROM product WHERE idProduct = '" + id + "';";

        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeServiceById(int id) {
        String sql = "DELETE FROM Service WHERE idService = '" + id + "';";

        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int update(IArticle article, String newName, float newPrice, String newDescription, int newIdCategory, int newIdSupplier) {
        String sql = "UPDATE Article SET Name = '" + newName + "', Price = '" + newPrice + "', Description = '" + newDescription + "', idCategory = '" + newIdCategory + "', idSupplier = '" + newIdSupplier + "' WHERE idArticle = '" + article.getIdArticle() + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public boolean articleExists(String name) {
        conn = DbConnection.getInstance();
        String sql = "SELECT count(*) AS count FROM Article WHERE Name = '" + name + "';";
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                int count = rs.getInt("count");
                return count == 1;
            }
            return false;
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean isProduct(String name) {
        conn = DbConnection.getInstance();
        String sql = "SELECT COUNT(*) AS COUNT FROM Article INNER JOIN Product ON idArticle = idProduct WHERE Name = '" + name + "';";
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                int count = rs.getInt("COUNT");
                return count == 1;
            }
            return false;
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean isService(String name) {
        conn = DbConnection.getInstance();
        String sql = "SELECT COUNT(*) AS COUNT FROM Article INNER JOIN Service ON idArticle = idService WHERE Name = '" + name + "';";
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                int count = rs.getInt("COUNT");
                return count == 1;
            }
            return false;
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public IProduct findProductByName(String name) {
        conn = DbConnection.getInstance();
        String sql = "SELECT * FROM Article INNER JOIN Product on idArticle = idProduct WHERE Name = '" + name + "';";
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.PRODUCT);
                product = (IProduct) factory.makeArticle();
                product.setIdArticle(rs.getInt("IdArticle"));
                product.setName(rs.getString("Name"));
                product.setPrice(rs.getFloat("Price"));
                product.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                product.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                product.setSupplier(supplier);

                product.setImage(rs.getBlob("Image"));
                return product;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public Service findServiceByName(String name) {
        String sql = "SELECT * FROM Article INNER JOIN Service on idArticle = idService WHERE Name = '" + name + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {

                factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.SERVICE);
                article = factory.makeArticle();

                article.setIdArticle(rs.getInt("IdArticle"));
                article.setName(rs.getString("Name"));
                article.setPrice(rs.getFloat("Price"));
                article.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                article.setCategory(category);


                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                article.setSupplier(supplier);

                return (Service) article;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public IProduct findProductById(int id) {
        conn = DbConnection.getInstance();
        String sql = "SELECT * FROM Article INNER JOIN Product on idArticle = idProduct WHERE idArticle = '" + id + "';";
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                product = new Product();
                product.setIdArticle(rs.getInt("IdArticle"));
                product.setName(rs.getString("Name"));
                product.setPrice(rs.getFloat("Price"));
                product.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                product.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                product.setSupplier(supplier);

                product.setImage(rs.getBlob("Image"));
                return product;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public Service findServiceById(int id) {
        String sql = "SELECT * FROM Article INNER JOIN Service on idArticle = idService WHERE idArticle = '" + id + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.SERVICE);
                article = factory.makeArticle();

                article.setIdArticle(rs.getInt("IdArticle"));
                article.setName(rs.getString("Name"));
                article.setPrice(rs.getFloat("Price"));
                article.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                article.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                article.setSupplier(supplier);

                return (Service) article;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public int addProduct(IProduct product) {
        String sql = "INSERT INTO Product (idProduct, Image) VALUES ('" + product.getIdArticle() + "','" + product.getImage() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int addService(IArticle service) {
        String sql = "INSERT INTO Service (idService) VALUES ('" + service.getIdArticle() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public ArrayList<IProduct> findAllProducts(){
        conn = DbConnection.getInstance();
        String sql = "SELECT * FROM Article INNER JOIN Product WHERE idArticle = idProduct;";
        rs = conn.executeQuery(sql);
        ArrayList<IProduct> products = new ArrayList<>();
        try{
            while (rs.next()) {
                factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.PRODUCT);
                product = (IProduct) factory.makeArticle();

                product.setIdArticle(rs.getInt("IdArticle"));
                product.setName(rs.getString("Name"));
                product.setPrice(rs.getFloat("Price"));
                product.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                product.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                product.setSupplier(supplier);

                product.setImage(rs.getBlob("Image"));
                products.add(product);
            }
            return products;
        }catch (SQLException e){
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }


    @Override
    public void addPhoto(File file, IProduct product) {
        String sql = "UPDATE Product SET image =? WHERE idProduct = '" + product.getIdArticle() + "';";
        conn = DbConnection.getInstance();
        conn.addPhoto(file, sql);
        conn.close();
    }

    @Override
    public IArticle findLastAddedArticle() {
        String sql = "SELECT * FROM Article ORDER BY idArticle DESC LIMIT 1;";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                article = new Article();
                article.setIdArticle(rs.getInt("IdArticle"));
                article.setName(rs.getString("Name"));
                article.setPrice(rs.getFloat("Price"));
                article.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                article.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                article.setSupplier(supplier);

                return article;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public IProduct findLastAddedProduct() {
        String sql = "SELECT * FROM Article ORDER BY idArticle DESC LIMIT 1;";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                AbstractFactory factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.PRODUCT);
                product = (IProduct) factory.makeArticle();
                product.setIdArticle(rs.getInt("IdArticle"));
                product.setName(rs.getString("Name"));
                product.setPrice(rs.getFloat("Price"));
                product.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                product.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                product.setSupplier(supplier);

                return product;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public ArrayList<IProduct> findAllProductsNotInInventory(int idPointOfSale) {
        conn = DbConnection.getInstance();
        String sql = "SELECT A.idArticle, A.Name, Price, A.Description, idCategory, idSupplier, Image FROM Article AS A, Product AS P WHERE A.idArticle = P.idProduct AND P.idProduct NOT IN (SELECT I.idProduct FROM Inventory AS I, PointOfSale AS P WHERE I.idPointOfSale = P.idPointOfSale AND P.idPointOfSale =  '" + idPointOfSale + "' );";

        rs = conn.executeQuery(sql);
        ArrayList<IProduct> products = new ArrayList<>();
        try{
            while (rs.next()) {
                factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.PRODUCT);
                product = (IProduct) factory.makeArticle();

                product.setIdArticle(rs.getInt("IdArticle"));
                product.setName(rs.getString("Name"));
                product.setPrice(rs.getFloat("Price"));
                product.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                product.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                product.setSupplier(supplier);

                product.setImage(rs.getBlob("Image"));
                products.add(product);
            }
            return products;
        }catch (SQLException e){
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public ArrayList<IProduct> findAllProductsInInventory(int idPointOfSale) {
        conn = DbConnection.getInstance();
        String sql = "SELECT A.idArticle, A.Name, Price, A.Description, idCategory, idSupplier, Image FROM Article AS A, Product AS P WHERE A.idArticle = P.idProduct AND P.idProduct IN (SELECT I.idProduct FROM Inventory AS I, PointOfSale AS P WHERE I.idPointOfSale = P.idPointOfSale AND P.idPointOfSale =  '" + idPointOfSale + "' );";

        rs = conn.executeQuery(sql);
        ArrayList<IProduct> products = new ArrayList<>();
        try{
            while (rs.next()) {
                factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.PRODUCT);
                product = (IProduct) factory.makeArticle();

                product.setIdArticle(rs.getInt("IdArticle"));
                product.setName(rs.getString("Name"));
                product.setPrice(rs.getFloat("Price"));
                product.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                product.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                product.setSupplier(supplier);

                product.setImage(rs.getBlob("Image"));
                products.add(product);
            }
            return products;
        }catch (SQLException e){
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public ArrayList<IArticle> findAllServicesProvidedByAPointOfSale(int idPointOfSale) {
        conn = DbConnection.getInstance();

        String sql = "SELECT A.idArticle, A.Name, Price, A.Description, idCategory, idSupplier FROM Article AS A, Service AS S, Provide AS P, PointOfSale AS PS WHERE A.idArticle = S.idService AND S.idService = P.idService AND PS.idPointOfSale = P.idPointOfSale AND PS.idPointOfSale = '" + idPointOfSale + "';";


        rs = conn.executeQuery(sql);
        ArrayList<IArticle> services = new ArrayList<>();
        try{
            while (rs.next()) {
                factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.SERVICE);
                article = factory.makeArticle();

                article.setIdArticle(rs.getInt("IdArticle"));
                article.setName(rs.getString("Name"));
                article.setPrice(rs.getFloat("Price"));
                article.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                article.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                article.setSupplier(supplier);

                services.add(article);
            }
            return services;
        } catch (SQLException e){
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public ArrayList<IArticle> findAllServicesNotProvidedByAPointOfSale(int idPointOfSale) {
        conn = DbConnection.getInstance();

        String sql = "SELECT A.idArticle, A.Name, Price, A.Description, idCategory, idSupplier FROM Article AS A, Service AS S WHERE A.idArticle = S.idService AND S.idService NOT IN (SELECT P.idService FROM Provide AS P, PointOfSale AS PS WHERE P.idPointOfSale = PS.idPointOfSale AND P.idPointOfSale =  '" + idPointOfSale + "');";

        rs = conn.executeQuery(sql);
        ArrayList<IArticle> services = new ArrayList<>();
        try{
            while (rs.next()) {
                factory = FactoryProvider.getFactory(FactoryProvider.FactoryType.SERVICE);
                article = factory.makeArticle();

                article.setIdArticle(rs.getInt("IdArticle"));
                article.setName(rs.getString("Name"));
                article.setPrice(rs.getFloat("Price"));
                article.setDescription(rs.getString("Description"));

                int idCategory = rs.getInt("idCategory");
                ICategoryDAO categoryDAO = CategoryDAO.getInstance();
                Category category = categoryDAO.findById(idCategory);
                article.setCategory(category);

                int idSupplier = rs.getInt("idSupplier");
                ISupplierDAO supplierDAO = SupplierDAO.getInstance();
                Supplier supplier = supplierDAO.findSupplierById(idSupplier);
                article.setSupplier(supplier);

                services.add(article);
            }
            return services;
        }catch (SQLException e){
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        } finally {
            conn.close();
        }
        return null;
    }

    @Override
    public int addComponent(IProduct product, int idComponent) {
        String sql = "INSERT INTO CompositeProduct (idCompositeProduct, idComponentProduct) VALUES ('" + product.getIdArticle() + "','" + idComponent + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }
}