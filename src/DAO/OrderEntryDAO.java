package DAO;


import Business.CartEntry;
import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Article.IArticle;
import Model.Order;
import Model.OrderEntry;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderEntryDAO implements IOrderEntryDAO {
    private static OrderEntryDAO instance = new OrderEntryDAO();
    private OrderEntry orderEntry;
    private static IDbConnection conn;
    private static ResultSet rs;
    private OrderEntryDAO() {
        orderEntry = null;
        conn = null;
        rs = null;
    }

    public static OrderEntryDAO getInstance() {
        return instance;
    }

    @Override
    public ArrayList<OrderEntry> findAllByIdOrder(int idOrder) {
        String sql = "SELECT * FROM OrderDetail INNER JOIN Myshop.Order ON OrderDetail.idOrder = Myshop.Order.idOrder WHERE Myshop.Order.idOrder = '" + idOrder + "';";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<OrderEntry> orderEntries = new ArrayList<>();

        try {
            while (rs.next()) {
                orderEntry = new OrderEntry();
                orderEntry.setIdOrderDetail(rs.getInt("IdOrderDetail"));
                orderEntry.setQuantity(rs.getInt("Quantity"));

                int idArticle = rs.getInt("idArticle");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IArticle article = articleDAO.findById(idArticle);
                orderEntry.setArticle(article);

                int idOrderFK = rs.getInt("idOrder");
                IOrderDAO orderDAO = OrderDAO.getInstance();
                Order order = orderDAO.findById(idOrderFK);
                orderEntry.setOrder(order);

                orderEntries.add(orderEntry);
            }
            return orderEntries;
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
    public int attachEntryToOrder(Order order, CartEntry cartEntry) {
        String sql = "INSERT INTO OrderDetail (idOrder, idArticle, Quantity) VALUES ('" + order.getIdOrder() + "','" + cartEntry.getArticle().getIdArticle() + "','" + cartEntry.getQuantity() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }
}
