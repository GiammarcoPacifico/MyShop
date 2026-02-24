package DAO;

import DbInterface.Command.DbOperationExecutor;
import DbInterface.Command.IDbOperation;
import DbInterface.Command.ReadOperation;
import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.PointOfSale.PointOfSale;
import Model.PointOfSale.Registration;
import Model.Users.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;

public class RegistrationDAO implements IRegistrationDAO {

    private static RegistrationDAO instance = new RegistrationDAO();

    private Registration registration;

    private static IDbConnection conn;

    private static ResultSet rs;

    private final String pattern = "yyyy-MM-dd";

    private SimpleDateFormat simpleDateFormat;

    private RegistrationDAO() {
        registration = null;
        conn = null;
        rs = null;
        simpleDateFormat = new SimpleDateFormat(pattern);
    }

    public static RegistrationDAO getInstance() { return instance; }

    @Override
    public Registration findById(int id) {
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        String sql = "SELECT * FROM Registration WHERE idRegistration = '" + id + "';";
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();

        try {
            rs.next();
            if (rs.getRow() == 1) {
                registration = new Registration();
                registration.setIdRegistration(rs.getInt("idRegistration"));
                registration.setDate(rs.getDate("Date"));

                int idCustomer = rs.getInt("idCustomer");
                IUserDAO userDAO = UserDAO.getInstance();
                Customer customer = userDAO.findCustomerById(idCustomer);
                registration.setCustomer(customer);

                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                registration.setPointOfSale(pointOfSale);

                return registration;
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
    public ArrayList<Registration> findAll() {
        String sql = "SELECT * FROM Registration;";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Registration> registrations = new ArrayList<>();

        try {
            while (rs.next()) {
                registration = new Registration();
                registration.setIdRegistration(rs.getInt("idRegistration"));
                registration.setDate(rs.getDate("Date"));

                int idCustomer = rs.getInt("idCustomer");
                IUserDAO userDAO = UserDAO.getInstance();
                Customer customer = userDAO.findCustomerById(idCustomer);
                registration.setCustomer(customer);

                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                registration.setPointOfSale(pointOfSale);
                registrations.add(registration);
            }
            return registrations;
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
    public ArrayList<Registration> findAllRegistrationByCustomerId(int idCustomer) {
        String sql = "SELECT * FROM Registration WHERE idCustomer = '" + idCustomer + "';";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Registration> registrations = new ArrayList<>();

        try {
            while (rs.next()) {
                registration = new Registration();
                registration.setIdRegistration(rs.getInt("idRegistration"));
                registration.setDate(rs.getDate("Date"));

                IUserDAO userDAO = UserDAO.getInstance();
                Customer customer = userDAO.findCustomerById(idCustomer);
                registration.setCustomer(customer);

                int idPointOfSale = rs.getInt("idPointOfSale");
                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                registration.setPointOfSale(pointOfSale);

                registrations.add(registration);
            }
            return registrations;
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
    public ArrayList<Registration> findAllRegistrationByPointOfSaleId(int idPointOfSale) {
        String sql = "SELECT * FROM Registration WHERE idPointOfSale = '" + idPointOfSale + "';";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Registration> registrations = new ArrayList<>();

        try {
            while (rs.next()) {
                registration = new Registration();
                registration.setIdRegistration(rs.getInt("idRegistration"));
                registration.setDate(rs.getDate("Date"));

                int idCustomer = rs.getInt("idCustomer");
                IUserDAO userDAO = UserDAO.getInstance();
                Customer customer = userDAO.findCustomerById(idCustomer);
                registration.setCustomer(customer);

                IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                PointOfSale pointOfSale = pointOfSaleDAO.findById(idPointOfSale);
                registration.setPointOfSale(pointOfSale);

                registrations.add(registration);
            }
            return registrations;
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
    public int addRegistration(int idCustomer, int idPointOfSale) {
        String sql = "INSERT INTO Registration (idCustomer, idPointOfSale, Date) VALUES ( '" + idCustomer + "', '" + idPointOfSale + "', '" + simpleDateFormat.format(Date.from(Instant.now())) + "' );";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeRegistrationByCustomerIdAndPointOFSaleId(int idCustomer, int idPointOfSale) {

        String sql = "DELETE FROM Registration WHERE idCustomer = '" + idCustomer + "' AND idPointOfSale = '"+ idPointOfSale + "';";

        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }
}
