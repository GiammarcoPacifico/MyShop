package DAO;

import Business.ShoppingCart;
import DbInterface.Command.DbOperationExecutor;
import DbInterface.Command.IDbOperation;
import DbInterface.Command.ReadOperation;
import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Order;
import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;
import org.bouncycastle.jcajce.provider.digest.SHA1;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;

public class OrderDAO implements IOrderDAO {

    private static OrderDAO instance = new OrderDAO();
    private Order order;

    private static IDbConnection conn;
    private static ResultSet rs;

    private final String pattern = "yyyy-MM-dd";
    private SimpleDateFormat simpleDateFormat;

    private OrderDAO() {
        order = null;
        conn = null;
        rs = null;
        simpleDateFormat = new SimpleDateFormat(pattern);
    }

    public static OrderDAO getInstance() { return instance; }

    @Override
    public Order findById(int id) {
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        String sql = "SELECT * FROM Myshop.Order WHERE idOrder = '" + id + "';";
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();

        try {
            rs.next();
            if (rs.getRow() == 1) {
                order = new Order();
                order.setIdOrder(rs.getInt("idOrder"));
                order.setDate(rs.getDate("Date"));
                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                order.setPointOfSale(pointOfSale);
                order.setState(Order.Status.valueOf(rs.getString("Status")));
                int idCustomer = rs.getInt("idCustomer");
                IUserDAO userDAO = UserDAO.getInstance();
                Customer customer = userDAO.findCustomerById(idCustomer);
                order.setCustomer(customer);

                return order;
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
    public ArrayList<Order> findAll() {
        String sql = "SELECT * FROM Myshop.Order;";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Order> orders = new ArrayList<>();

        try {
            while (rs.next()) {
                order = new Order();
                order.setIdOrder(rs.getInt("idOrder"));
                order.setDate(rs.getDate("Date"));
                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                order.setPointOfSale(pointOfSale);
                order.setState(Order.Status.valueOf(rs.getString("Status")));
                int idCustomer = rs.getInt("idCustomer");
                IUserDAO userDAO = UserDAO.getInstance();
                Customer customer = userDAO.findCustomerById(idCustomer);
                order.setCustomer(customer);
                orders.add(order);
            }
            return orders;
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
    public Order findLastOrderByCustomer(Customer customer) {
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        String sql = "SELECT * FROM Myshop.Order WHERE idCustomer = '" + customer.getId() + "' ORDER BY idOrder DESC LIMIT 1;";
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                order = new Order();
                order.setIdOrder(rs.getInt("idOrder"));
                order.setDate(rs.getDate("Date"));
                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                order.setPointOfSale(pointOfSale);
                order.setState(Order.Status.valueOf(rs.getString("Status")));
                order.setCustomer(customer);
                return order;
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
    public int addOrder(Customer customer) {
        String sql = "INSERT INTO Myshop.Order (idCustomer, Date, idPointOfSale) VALUES ('" + customer.getId() + "','" + simpleDateFormat.format(Date.from(Instant.now())) + "', '" + ShoppingCart.getInstance().getPointOfSale().getId() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public ArrayList<Order> findAllByCustomer(Customer customer) {
        String sql = "SELECT * FROM Myshop.Order WHERE idCustomer = '" + customer.getId() + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Order> orders = new ArrayList<>();
        try {
            while (rs.next()) {
                order = new Order();
                order.setIdOrder(rs.getInt("idOrder"));
                order.setDate(rs.getDate("Date"));
                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                order.setPointOfSale(pointOfSale);
                order.setState(Order.Status.valueOf(rs.getString("Status")));
                order.setCustomer(customer);
                orders.add(order);
            }
            return orders;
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
}
