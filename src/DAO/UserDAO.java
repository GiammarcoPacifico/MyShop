package DAO;

import DbInterface.Command.DbOperationExecutor;
import DbInterface.Command.IDbOperation;
import DbInterface.Command.ReadOperation;
import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Article.IArticle;
import Model.PointOfSale.PointOfSale;
import Model.Users.Admin;
import Model.Users.Customer;
import Model.Users.Manager;
import Model.Users.User;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class UserDAO implements IUserDAO {

    private static UserDAO instance = new UserDAO();
    private User user;
    private Customer customer;
    private Manager manager;
    private Admin admin;
    private static IDbConnection conn;
    private static ResultSet rs;

    private UserDAO() {
        user = null;
        manager = null;
        customer = null;
        conn = null;
        rs = null;
    }

    public static UserDAO getInstance() {
        return instance;
    }

    @Override
    public User findById(int id) {
        String sql = "SELECT * FROM Myshop.User WHERE idUser = '" + id + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                user = new User();
                user.setId(rs.getInt("IdUser"));
                user.setName(rs.getString("Name"));
                user.setSurname(rs.getString("Surname"));
                user.setUsername(rs.getString("Username"));
                user.setPassword(rs.getString("Password"));
                user.setEmail(rs.getString("Email"));
                user.setTelephone(rs.getString("Telephone"));
                user.setDateOfBirth(rs.getDate("DateOfBirth"));
                user.setAddress(rs.getString("Address"));
                user.setProfession(rs.getString("Profession"));
                return user;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        }
        return null;
    }

    @Override
    public User findByUsername(String username) {
        String sql = "SELECT * FROM Myshop.User WHERE Username = '" + username + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                user = new User();
                user.setId(rs.getInt("IdUser"));
                user.setName(rs.getString("Name"));
                user.setSurname(rs.getString("Surname"));
                user.setUsername(rs.getString("Username"));
                user.setPassword(rs.getString("Password"));
                user.setEmail(rs.getString("Email"));
                user.setTelephone(rs.getString("Telephone"));
                user.setDateOfBirth(rs.getDate("DateOfBirth"));
                user.setAddress(rs.getString("Address"));
                user.setProfession(rs.getString("Profession"));
                return user;
            }
        } catch (SQLException e) {
            // handle any errors
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        }
        return null;
    }

    @Override
    public ArrayList<User> findAll() {
        String sql = "SELECT * FROM Myshop.User;";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        ArrayList<User> users = new ArrayList<>();
        try {
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("IdUser"));
                user.setName(rs.getString("Name"));
                user.setSurname(rs.getString("Surname"));
                user.setUsername(rs.getString("Username"));
                user.setPassword(rs.getString("Password"));
                user.setEmail(rs.getString("Email"));
                user.setTelephone(rs.getString("Telephone"));
                user.setDateOfBirth(rs.getDate("DateOfBirth"));
                user.setAddress(rs.getString("Address"));
                user.setProfession(rs.getString("Profession"));
                users.add(user);
            }
            return users;
        } catch (SQLException e) {
            // Gestisce le differenti categorie d'errore
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // Gestisce le differenti categorie d'errore
            System.out.println("Resultset: " + e.getMessage());
        }
        return null;
    }

    @Override
    public int add(User user) {
        String sql = "INSERT INTO Myshop.User (Name, Surname, Email, Username, Password, Telephone, DateOfBirth, Address, Profession) VALUES ('" + user.getName() + "','" + user.getSurname() + "','" + user.getEmail() + "','" + user.getUsername()  + "' , '" + user.getPassword() + "','" + user.getTelephone() + "','" + user.getDateOfBirth() + "','" + user.getAddress() + "','" + user.getProfession() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int addCustomer(Customer customer) {
        String sql = "INSERT INTO Customer (idCustomer, Status, FavoriteChannel) VALUES ('" + customer.getId() + "','" + customer.getStatus() + "', '" + customer.getFavoriteChannel() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int addManger(Manager manager) {
        String sql = "INSERT INTO Manager (idManager, Salary) VALUES ('" + manager.getId() + "','" + manager.getSalary() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int addAdmin(Admin admin) {
        String sql = "INSERT INTO Admin (idManager) VALUES ('" + admin.getId() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeById(int id) {
        String sql = "DELETE FROM Myshop.User WHERE idUser = '" + id + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeByUsername(String username) {
        String sql = "DELETE FROM Myshop.User WHERE Username = '" + username + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int update(User user, String newName, String newSurname, String newUsername, String newEmail, String newPassword, String newTelephone, Date newDateOfBirth, String newAddress, String newProfession) {
        String sql = "UPDATE Myshop.User SET Name = '" + newName + "' , Surname = '" + newSurname + "' , Username = '" + newUsername + "' , Email = '" + newEmail + "' , Password = '" + newPassword + "' , Telephone = '" + newTelephone + "' , DateOfBirth = '" + newDateOfBirth + "' , Address = '" + newAddress + "' , Profession = '" + newProfession + "' WHERE idUser = '" + user.getId() + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public boolean userExists(String username) {
        String sql = "SELECT COUNT(*) AS COUNT FROM Myshop.User WHERE Username = '" + username + "';";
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
    public boolean checkCredentials(String username, String password) {
        String sql = "SELECT COUNT(*) AS COUNT FROM Myshop.User WHERE Username = '" + username + "' AND Password = '" + password + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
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

    public boolean isCustomer(String username) {
        String sql = "SELECT COUNT(*) AS COUNT FROM Myshop.User INNER JOIN Customer ON idUser = idCustomer WHERE Username='" + username + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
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

    public boolean isManager(String username) {
        String sql = "SELECT COUNT(*) AS COUNT FROM Myshop.User INNER JOIN Manager ON idUser = idManager WHERE Username='" + username + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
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

    public boolean isAdmin(String username) {
        String sql = "SELECT COUNT(*) AS COUNT FROM Myshop.User INNER JOIN Admin ON idUser = idAdmin WHERE Username='" + username + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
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

    public Customer findCustomerByUsername(String username) {
        String sql = "SELECT * FROM Myshop.User INNER JOIN Customer ON idUser = idCustomer WHERE Username = '" + username + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                customer = new Customer();
                customer.setId(rs.getInt("IdUser"));
                customer.setName(rs.getString("Name"));
                customer.setSurname(rs.getString("Surname"));
                customer.setUsername(rs.getString("Username"));
                customer.setPassword(rs.getString("Password"));
                customer.setEmail(rs.getString("Email"));
                customer.setTelephone(rs.getString("Telephone"));
                customer.setDateOfBirth(rs.getDate("DateOfBirth"));
                customer.setAddress(rs.getString("Address"));
                customer.setProfession(rs.getString("Profession"));
                customer.setStatus(Customer.Status.valueOf(rs.getString("Status")));
                return customer;
            }
        } catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return null;
    }

    public Manager findManagerByUsername(String username) {
        String sql = "SELECT * FROM Myshop.User INNER JOIN Manager ON idUser = idManager WHERE Username = '" + username + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                manager = new Manager();
                manager.setId(rs.getInt("IdUser"));
                manager.setName(rs.getString("Name"));
                manager.setSurname(rs.getString("Surname"));
                manager.setUsername(rs.getString("Username"));
                manager.setPassword(rs.getString("Password"));
                manager.setEmail(rs.getString("Email"));
                manager.setTelephone(rs.getString("Telephone"));
                manager.setDateOfBirth(rs.getDate("DateOfBirth"));
                manager.setAddress(rs.getString("Address"));
                manager.setProfession(rs.getString("Profession"));
                manager.setSalary(rs.getFloat("Salary"));
                return manager;
            }
        } catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return null;
    }

    @Override
    public Admin findAdminByUsername(String username) {
        String sql = "SELECT * FROM Myshop.User INNER JOIN Admin ON idUser = idAdmin WHERE Username = '" + username + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                admin = new Admin();
                admin.setId(rs.getInt("IdUser"));
                admin.setName(rs.getString("Name"));
                admin.setSurname(rs.getString("Surname"));
                admin.setUsername(rs.getString("Username"));
                admin.setPassword(rs.getString("Password"));
                admin.setEmail(rs.getString("Email"));
                admin.setTelephone(rs.getString("Telephone"));
                admin.setDateOfBirth(rs.getDate("DateOfBirth"));
                admin.setAddress(rs.getString("Address"));
                admin.setProfession(rs.getString("Profession"));
                return admin;
            }
        } catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return null;
    }

    @Override
    public Customer findCustomerById(int id) {
        String sql = "SELECT * FROM Myshop.User INNER JOIN Customer ON idUser = idCustomer WHERE idUser = '" + id + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                customer = new Customer();
                customer.setId(rs.getInt("IdUser"));
                customer.setName(rs.getString("Name"));
                customer.setSurname(rs.getString("Surname"));
                customer.setUsername(rs.getString("Username"));
                customer.setPassword(rs.getString("Password"));
                customer.setEmail(rs.getString("Email"));
                customer.setTelephone(rs.getString("Telephone"));
                customer.setDateOfBirth(rs.getDate("DateOfBirth"));
                customer.setAddress(rs.getString("Address"));
                customer.setProfession(rs.getString("Profession"));
                customer.setStatus(Customer.Status.valueOf(rs.getString("Status")));
                return customer;
            }
        } catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return null;
    }

    @Override
    public Manager findManagerById(int id) {
        String sql = "SELECT * FROM Myshop.User INNER JOIN Manager ON idUser = idmanager WHERE idUser = '" + id + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                manager = new Manager();
                manager.setId(rs.getInt("IdUser"));
                manager.setName(rs.getString("Name"));
                manager.setSurname(rs.getString("Surname"));
                manager.setUsername(rs.getString("Username"));
                manager.setPassword(rs.getString("Password"));
                manager.setEmail(rs.getString("Email"));
                manager.setTelephone(rs.getString("Telephone"));
                manager.setDateOfBirth(rs.getDate("DateOfBirth"));
                manager.setAddress(rs.getString("Address"));
                manager.setProfession(rs.getString("Profession"));
                manager.setSalary(rs.getFloat("salary"));
                return manager;
            }
        } catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return null;
    }

    @Override
    public Admin findAdminById(int id) {
        String sql = "SELECT * FROM Myshop.User INNER JOIN admin ON idUser = idAdmin WHERE idUser = '" + id + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                admin = new Admin();
                admin.setId(rs.getInt("IdUser"));
                admin.setName(rs.getString("Name"));
                admin.setSurname(rs.getString("Surname"));
                admin.setUsername(rs.getString("Username"));
                admin.setPassword(rs.getString("Password"));
                admin.setEmail(rs.getString("Email"));
                admin.setTelephone(rs.getString("Telephone"));
                admin.setDateOfBirth(rs.getDate("DateOfBirth"));
                admin.setAddress(rs.getString("Address"));
                admin.setProfession(rs.getString("Profession"));
                return admin;
            }
        } catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return null;
    }

    @Override
    public ArrayList<Customer> findAllCustomer() {
        String sql = "SELECT * FROM Customer, Myshop.User WHERE idUser = idCustomer;";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Customer> customers = new ArrayList<>();

        try {
            while (rs.next()) {
                customer = new Customer();
                customer.setId(rs.getInt("IdCustomer"));
                customer.setEmail(rs.getString("Email"));
                customer.setUsername(rs.getString("Username"));
                customer.setPassword(rs.getString("Password"));
                customer.setName(rs.getString("Name"));
                customer.setSurname(rs.getString("Surname"));
                customer.setTelephone(rs.getString("Telephone"));
                customer.setDateOfBirth(rs.getDate("DateOfBirth"));
                customer.setAddress(rs.getString("Address"));
                customer.setProfession(rs.getString("Profession"));
                customer.setStatus(Customer.Status.valueOf(rs.getString("Status")));
                customers.add(customer);
            }
            return customers;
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
    public ArrayList<Manager> findAllManager() {
        String sql = "SELECT * FROM Manager, Myshop.User WHERE idUser = idManager;";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Manager> managers = new ArrayList<>();
        try {
            while (rs.next()) {
                manager = new Manager();
                manager.setId(rs.getInt("IdManager"));
                manager.setEmail(rs.getString("Email"));
                manager.setUsername(rs.getString("Username"));
                manager.setPassword(rs.getString("Password"));
                manager.setName(rs.getString("Name"));
                manager.setSurname(rs.getString("Surname"));
                manager.setTelephone(rs.getString("Telephone"));
                manager.setDateOfBirth(rs.getDate("DateOfBirth"));
                manager.setAddress(rs.getString("Address"));
                manager.setProfession(rs.getString("Profession"));
                manager.setSalary(rs.getFloat("Salary"));
                managers.add(manager);
            }
            return managers;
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
    public ArrayList<Manager> findAllManagerWithoutPointOfSale() {
        String sql = "SELECT * FROM Manager, Myshop.User WHERE idUser = idManager AND idManager NOT IN (SELECT idManager FROM PointOfSale);";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Manager> managers = new ArrayList<>();

        try {
            while (rs.next()) {
                manager = new Manager();
                manager.setId(rs.getInt("IdManager"));
                manager.setEmail(rs.getString("Email"));
                manager.setUsername(rs.getString("Username"));
                manager.setPassword(rs.getString("Password"));
                manager.setName(rs.getString("Name"));
                manager.setSurname(rs.getString("Surname"));
                manager.setTelephone(rs.getString("Telephone"));
                manager.setDateOfBirth(rs.getDate("DateOfBirth"));
                manager.setAddress(rs.getString("Address"));
                manager.setProfession(rs.getString("Profession"));
                manager.setSalary(rs.getFloat("Salary"));
                managers.add(manager);
            }
            return managers;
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
    public ArrayList<Customer> findAllCustomerSubscribedToAPointOfSale(int idManager) {
        String sql = "SELECT * FROM Myshop.User AS U, Customer AS C, PointOfSale AS P, Registration AS R WHERE U.idUser = C.idCustomer AND C.idCustomer = R.idCustomer AND P.idPointOfSale = R.idPointOfSale AND P.idManager IN (SELECT idManager FROM Manager AS M WHERE  M.idManager = '" + idManager + "');";
        //String sql = "SELECT C.idCustomer, U.Username, U.Email, U.Password, C.Status FROM Myshop.User AS U, Customer AS C, PointOfSale AS P, Registration AS R WHERE U.idUser = C.idCustomer AND C.idCustomer = R.idCustomer AND P.idPointOfSale = R.idPointOfSale AND P.idManager IN (SELECT idManager FROM Manager AS M WHERE  M.idManager = '" + idManager + "');";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Customer> customers = new ArrayList<>();
        try {
            while (rs.next()) {
                customer = new Customer();
                customer.setId(rs.getInt("idCustomer"));
                customer.setEmail(rs.getString("Email"));
                customer.setUsername(rs.getString("Username"));
                customer.setPassword(rs.getString("Password"));
                customer.setName(rs.getString("Name"));
                customer.setSurname(rs.getString("Surname"));
                customer.setTelephone(rs.getString("Telephone"));
                customer.setDateOfBirth(rs.getDate("DateOfBirth"));
                customer.setAddress(rs.getString("Address"));
                customer.setProfession(rs.getString("Profession"));
                customer.setStatus(Customer.Status.valueOf(rs.getString("Status")));
                customers.add(customer);
            }
            return customers;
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
    public int changeCustomerStatus(Customer customer, String status) {
        String sql = "UPDATE Customer SET Status = '" + status + "' WHERE idCustomer = '" + customer.getId() + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public boolean hasCustomerBoughtArticle(Customer customer, IArticle article) {
        String sql = "SELECT COUNT(*) AS COUNT FROM Customer AS C, myshop.Order AS O, OrderDetail AS D, Article AS A WHERE C.idCustomer = O.idCustomer AND O.idOrder = D.idOrder AND D.idArticle = A.idArticle AND A.idArticle = '" + article.getIdArticle() + "' AND C.idCustomer = '" + customer.getId() + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try {
            rs.next();
            if (rs.getRow() == 1) {
                int count = rs.getInt("COUNT");
                return count >= 1;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public ArrayList<User> findAllUnusedUsers() {
        String sql = "SELECT * FROM User WHERE idUser NOT IN (SELECT idCustomer FROM Customer) AND idUser NOT IN (SELECT idManager FROM Manager) AND idUser NOT IN (SELECT idAdmin FROM Admin);";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        ArrayList<User> users = new ArrayList<>();
        try{
            while (rs.next()) {
                user = new User();
                user.setId(rs.getInt("IdUser"));
                user.setName(rs.getString("Name"));
                user.setSurname(rs.getString("Surname"));
                user.setUsername(rs.getString("Username"));
                user.setPassword(rs.getString("Password"));
                user.setEmail(rs.getString("Email"));
                user.setTelephone(rs.getString("Telephone"));
                user.setDateOfBirth(rs.getDate("DateOfBirth"));
                user.setAddress(rs.getString("Address"));
                user.setProfession(rs.getString("Profession"));
                users.add(user);
            }
            return users;
        }catch (SQLException e){
            System.out.println("SQLException: " + e.getMessage());
            System.out.println("SQLState: " + e.getSQLState());
            System.out.println("VendorError: " + e.getErrorCode());
        } catch (NullPointerException e) {
            // handle any errors
            System.out.println("Resultset: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean isCustomerSubscribed(int idCustomer, String pointOfSaleName) {
        String sql = "SELECT COUNT(R.idRegistration) AS COUNT FROM PointOfSale AS P, Customer AS C, Registration AS R WHERE P.idPointOfSale = R.idPointOfSale AND C.idCustomer = R.idCustomer AND C.idCustomer = '" + idCustomer + "' AND P.Name = '" + pointOfSaleName + "';";
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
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
}
