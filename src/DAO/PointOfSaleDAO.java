package DAO;

import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Article.IArticle;
import Model.Users.Manager;
import Model.PointOfSale.PointOfSale;
import Model.Users.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PointOfSaleDAO implements IPointOfSaleDAO {

    private static PointOfSaleDAO instance = new PointOfSaleDAO();
    private PointOfSale pointOfSale;
    private static IDbConnection conn;
    private static ResultSet rs;

    private PointOfSaleDAO() {
        pointOfSale = null;
        conn = null;
        rs = null;
    }

    public static PointOfSaleDAO getInstance() {
        return instance;
    }

    @Override
    public PointOfSale findById(int id) {

        String sql = "SELECT * FROM PointOfSale WHERE idPointOfSale = '" + id + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);

        try {
            rs.next();
            if (rs.getRow() == 1) {
                pointOfSale = new PointOfSale();
                pointOfSale.setId((rs.getInt("idPointOfSale")));
                pointOfSale.setName(rs.getString("Name"));
                pointOfSale.setCity(rs.getString("City"));
                pointOfSale.setAddress(rs.getString("Address"));

                int idManager = rs.getInt("idManager");
                IUserDAO userDAO = UserDAO.getInstance();
                Manager manager = userDAO.findManagerById(idManager);
                pointOfSale.setManager(manager);

                return pointOfSale;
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
    public PointOfSale findByName(String name) {

        String sql = "SELECT * FROM PointOfSale WHERE name = '" + name + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);

        try {
            rs.next();
            if (rs.getRow() == 1) {
                pointOfSale = new PointOfSale();
                pointOfSale.setId((rs.getInt("idPointOfSale")));
                pointOfSale.setName(rs.getString("Name"));
                pointOfSale.setCity(rs.getString("City"));
                pointOfSale.setAddress(rs.getString("Address"));

                int idManager = rs.getInt("idManager");
                IUserDAO userDAO = UserDAO.getInstance();
                Manager manager = userDAO.findManagerById(idManager);
                pointOfSale.setManager(manager);

                return pointOfSale;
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
    public ArrayList<PointOfSale> findAll() {
        String sql = "SELECT * FROM PointOfSale;";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<PointOfSale> pointOfSales = new ArrayList<>();

        IUserDAO userDAO = UserDAO.getInstance();
        ArrayList<Manager> managers = userDAO.findAllManager();

        try {
            while (rs.next()) {
                pointOfSale = new PointOfSale();
                pointOfSale.setId((rs.getInt("idPointOfSale")));
                pointOfSale.setName(rs.getString("Name"));
                pointOfSale.setCity(rs.getString("City"));
                pointOfSale.setAddress(rs.getString("Address"));

                int idManager = rs.getInt("idManager");
                for (Manager manager: managers) {
                    if (manager.getId() == idManager) {
                        pointOfSale.setManager(manager);
                    }
                }
                pointOfSales.add(pointOfSale);
            }
            return pointOfSales;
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
    public int add(PointOfSale pointOfSale) {

        String sql = "INSERT INTO PointOfSale (Name, City, idManager, Address) VALUES ('"+ pointOfSale.getName() + "','" + pointOfSale.getCity()  + "','" + pointOfSale.getManager().getId() + "', '" + pointOfSale.getAddress() + "');";

        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();

        return rowCount;

    }

    @Override
    public PointOfSale findByManagerId(int idManager) {
        String sql = "SELECT * FROM PointOfSale WHERE idManager = '" + idManager + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);

        try {
            rs.next();
            if (rs.getRow() == 1) {
                pointOfSale = new PointOfSale();
                pointOfSale.setId((rs.getInt("idPointOfSale")));
                pointOfSale.setName(rs.getString("Name"));
                pointOfSale.setCity(rs.getString("City"));
                pointOfSale.setAddress(rs.getString("Address"));

                IUserDAO userDAO = UserDAO.getInstance();
                Manager manager = userDAO.findManagerById(idManager);
                pointOfSale.setManager(manager);

                return pointOfSale;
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
    public ArrayList<PointOfSale> findAllNotSubscribedPointOfSale(User user) {
        String sql = "SELECT P.idPointOfSale, myshop.P.Name, City, Address, idManager FROM PointOfSale AS P WHERE P.idPointOfSale NOT IN (SELECT idPointOfSale FROM Registration AS R, Customer AS C WHERE R.idCustomer = C.idCustomer AND C.idCustomer = '" + user.getId() + "')";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<PointOfSale> pointOfSales = new ArrayList<>();

        IUserDAO userDAO = UserDAO.getInstance();
        ArrayList<Manager> managers = userDAO.findAllManager();

        try {
            while (rs.next()) {
                pointOfSale = new PointOfSale();
                pointOfSale.setId((rs.getInt("idPointOfSale")));
                pointOfSale.setName(rs.getString("Name"));
                pointOfSale.setCity(rs.getString("City"));
                pointOfSale.setAddress(rs.getString("Address"));

                int idManager = rs.getInt("idManager");
                for (Manager manager: managers) {
                    if (manager.getId() == idManager) {
                        pointOfSale.setManager(manager);
                    }
                }
                pointOfSales.add(pointOfSale);
            }
            return pointOfSales;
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
    public ArrayList<PointOfSale> findAllSubscribedPointOfSale(User user) {
        String sql = "SELECT P.idPointOfSale, myshop.P.Name, City, Address, idManager FROM PointOfSale AS P WHERE P.idPointOfSale IN (SELECT idPointOfSale FROM Registration AS R, Customer AS C WHERE R.idCustomer = C.idCustomer AND C.idCustomer = '" + user.getId() + "')";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<PointOfSale> pointOfSales = new ArrayList<>();

        IUserDAO userDAO = UserDAO.getInstance();
        ArrayList<Manager> managers = userDAO.findAllManager();

        try {
            while (rs.next()) {
                pointOfSale = new PointOfSale();
                pointOfSale.setId((rs.getInt("idPointOfSale")));
                pointOfSale.setName(rs.getString("Name"));
                pointOfSale.setCity(rs.getString("City"));
                pointOfSale.setAddress(rs.getString("Address"));

                int idManager = rs.getInt("idManager");
                for (Manager manager: managers) {
                    if (manager.getId() == idManager) {
                        pointOfSale.setManager(manager);
                    }
                }
                pointOfSales.add(pointOfSale);
            }
            return pointOfSales;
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
    public int addService(PointOfSale pointOfSale, IArticle service) {
        String sql = "INSERT INTO Provide (idPointOfSale, idService) VALUES ('" + pointOfSale.getId() + "', '" + service.getIdArticle() + "');";

        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();

        return rowCount;
    }
}
