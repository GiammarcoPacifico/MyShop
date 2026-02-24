package DAO;

import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Supplier;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SupplierDAO implements ISupplierDAO{
    private static SupplierDAO instance = new SupplierDAO();
    private Supplier supplier;
    private static IDbConnection conn;
    private static ResultSet rs;

    private SupplierDAO(){
        supplier = null;
        conn = null;
        rs = null;
    }

    public static SupplierDAO getInstance(){
        return instance;
    }

    @Override
    public Supplier findSupplierById(int id) {
        String sql = "SELECT * FROM Supplier WHERE idSupplier = '" + id + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                supplier = new Supplier();
                supplier.setidSupplier(rs.getInt("IdSupplier"));
                supplier.setName(rs.getString("Name"));
                supplier.setWeb(rs.getString("Web"));
                supplier.setCity(rs.getString("City"));
                supplier.setAddress(rs.getString("Address"));
                return supplier;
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
    public Supplier findSupplierByName(String name) {
        String sql = "SELECT * FROM Supplier WHERE Name = '" + name + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        try {
            rs.next();
            if (rs.getRow() == 1) {
                supplier = new Supplier();
                supplier.setidSupplier(rs.getInt("IdSupplier"));
                supplier.setName(rs.getString("Name"));
                supplier.setWeb(rs.getString("Web"));
                supplier.setCity(rs.getString("City"));
                supplier.setAddress(rs.getString("Address"));
                return supplier;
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
    public ArrayList<Supplier> findAll() {
        String sql = "SELECT * FROM Supplier;";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Supplier> suppliers = new ArrayList<>();
        try {
            while (rs.next()){
                supplier = new Supplier();
                supplier.setidSupplier(rs.getInt("IdSupplier"));
                supplier.setName(rs.getString("Name"));
                supplier.setWeb(rs.getString("Web"));
                supplier.setCity(rs.getString("City"));
                supplier.setAddress(rs.getString("Address"));
                suppliers.add(supplier);
            }
            return suppliers;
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
    public int add(Supplier supplier) {
        String sql = "INSERT INTO Supplier (IdSupplier, Name, Web, City, Address) VALUES ('" + supplier.getIdSupplier() + "','" + supplier.getName() + "','" + supplier.getWeb()  + "' , '" + supplier.getCity() + "','" + supplier.getAddress() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeByName(String name) {
        String sql = "DELETE FROM Supplier WHERE Name ='" + name + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int update(Supplier supplier, String newName, String newWeb, String newCity, String newAddress) {
        String sql = "UPDATE Supplier SET Name = '" + newName + "', Web = '" + newWeb + "', City = '" + newCity + "', Address = '" + newAddress + "' WHERE idSupplier = '" + supplier.getIdSupplier() + "';";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public boolean supplierExists(String name) {
        String sql = "SELECT COUNT(*) AS COUNT FROM Supplier WHERE Name = '" + name + "';";
        conn = DbConnection.getInstance();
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
}
