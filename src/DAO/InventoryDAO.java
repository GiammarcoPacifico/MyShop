package DAO;

import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Product.IProduct;
import Model.PointOfSale.Inventory;
import Model.PointOfSale.PointOfSale;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class InventoryDAO implements IInventoryDAO {

    private static InventoryDAO instance = new InventoryDAO();
    private Inventory inventory;
    private static IDbConnection conn;
    private static ResultSet rs;

    private InventoryDAO() {
        inventory = null;
        conn = null;
        rs = null;
    }

    public static InventoryDAO getInstance() {
        return instance;
    }


    @Override
    public Inventory findInventoryById(int id) {
        String sql = "SELECT * FROM Inventory WHERE idInventory = '" + id + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                inventory = new Inventory();
                inventory.setIdInventory(rs.getInt("idInventory"));
                inventory.setQuantity(rs.getInt("Quantity"));
                inventory.setLane(rs.getString("Lane"));
                inventory.setShelf(rs.getInt("Shelf"));

                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                inventory.setPointOfSale(pointOfSale);

                int idProduct = rs.getInt("idProduct");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IProduct product = articleDAO.findProductById(idProduct);
                inventory.setProduct(product);

                return inventory;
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
    public ArrayList<Inventory> findAll() {
        String sql = "SELECT * FROM Inventory;";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Inventory> inventories = new ArrayList<>();
        try {
            while (rs.next()) {
                inventory = new Inventory();
                inventory.setIdInventory(rs.getInt("idInventory"));
                inventory.setQuantity(rs.getInt("Quantity"));
                inventory.setLane(rs.getString("Lane"));
                inventory.setShelf(rs.getInt("Shelf"));

                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                inventory.setPointOfSale(pointOfSale);

                int idProduct = rs.getInt("idProduct");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IProduct product = articleDAO.findProductById(idProduct);
                inventory.setProduct(product);

                inventories.add(inventory);
            }
            return inventories;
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
    public int add(Inventory inventory) {
        String sql = "INSERT INTO Inventory (Quantity, idPointOfSale, idProduct, Lane, Shelf) VALUES ('" + inventory.getQuantity() + "','" + inventory.getPointOfSale().getId() + "','" + inventory.getProduct().getIdArticle() + "','" + inventory.getLane()  + "', '" + inventory.getShelf() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeByIdInventory(int id) {
        String sql = "DELETE FROM Inventory WHERE idInventory = '" + id + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeByIdProduct(int id) {
        String sql = "DELETE FROM Inventory WHERE idProduct = '" + id + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public boolean inventoryExists(int id) {
        String sql = "SELECT COUNT(*) AS COUNT FROM Inventory WHERE idInventory = '" + id + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                int count = rs.getInt("COUNT");
                return count == 1;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ArrayList<Inventory> findAllInvetoriesByIdPOS(int idPointOfSale) {
        String sql = "SELECT idInventory, Quantity, idProduct, Lane, Shelf, P.idPointOfSale FROM Inventory AS I, PointOfSale AS P  WHERE P.idPointOfSale = I.idPointOfSale AND P.idPointOFSale = '" + idPointOfSale + "' ;";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Inventory> inventories = new ArrayList<>();
        try {
            while (rs.next()) {
                inventory = new Inventory();
                inventory.setIdInventory(rs.getInt("idInventory"));
                inventory.setQuantity(rs.getInt("Quantity"));
                inventory.setLane(rs.getString("Lane"));
                inventory.setShelf(rs.getInt("Shelf"));

                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                inventory.setPointOfSale(pointOfSale);

                int idProduct = rs.getInt("idProduct");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IProduct product = articleDAO.findProductById(idProduct);
                inventory.setProduct(product);

                inventories.add(inventory);
            }
            return inventories;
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
    public Inventory findInventoryByIdProductAndIdPointOfSale(int idProduct, int idPointOfSale) {
        String sql = "SELECT * FROM Inventory WHERE idProduct = '" + idProduct + "' AND idPointOfSale = '" + idPointOfSale + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                inventory = new Inventory();
                inventory.setIdInventory(rs.getInt("idInventory"));
                inventory.setQuantity(rs.getInt("Quantity"));
                inventory.setLane(rs.getString("Lane"));
                inventory.setShelf(rs.getInt("Shelf"));

                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                inventory.setPointOfSale(pointOfSale);

                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IProduct product = articleDAO.findProductById(idProduct);
                inventory.setProduct(product);

                return inventory;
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
    public int increaseQuantity(Inventory inventory, int newQuantity) {
        int quantity = inventory.getQuantity() + newQuantity;
        String sql = "UPDATE Inventory SET Quantity = '" + quantity + "' WHERE idInventory = '" + inventory.getIdInventory() + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int decreaseQuantity(Inventory inventory, int quantityToSubtract) {
        int quantity;

        if (inventory.getQuantity() < quantityToSubtract) {
            quantity = 0;
        } else {
            quantity = inventory.getQuantity() - quantityToSubtract;
        }

        String sql = "UPDATE Inventory SET Quantity = '" + quantity + "' WHERE idInventory = '" + inventory.getIdInventory() + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

}