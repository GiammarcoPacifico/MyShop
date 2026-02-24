package DAO;

import DbInterface.Command.DbOperationExecutor;
import DbInterface.Command.IDbOperation;
import DbInterface.Command.ReadOperation;
import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Article.Category;
import Model.Users.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CategoryDAO implements ICategoryDAO {
    private static CategoryDAO instance = new CategoryDAO();
    private Category category;
    private static IDbConnection conn;
    private static ResultSet rs;
    private CategoryDAO() {
        category = null;
        conn = null;
        rs = null;
    }

    public static CategoryDAO getInstance() { return instance; }

    @Override
    public Category findByName(String name) {
        String sql = "SELECT * FROM Category WHERE Name = '" + name + "';";
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try{
            rs.next();
            if(rs.getRow() == 1){
                category = new Category();
                category.setIdCategory(rs.getInt("idCategory"));
                category.setName(rs.getString("Name"));
                category.setArticleType(Category.Type.valueOf(rs.getString("Type")));

                return category;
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
    public Category findById(int id) {
        String sql = "SELECT * FROM Category WHERE idCategory = '" + id + "';";
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        try{
            rs.next();
            if(rs.getRow() == 1){
                category = new Category();
                category.setIdCategory(rs.getInt("idCategory"));
                category.setName(rs.getString("Name"));
                category.setArticleType(Category.Type.valueOf(rs.getString("Type")));

                return category;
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
    public ArrayList<Category> findAll() {
        String sql = "SELECT * FROM Category;";
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        ArrayList<Category> categories = new ArrayList<>();
        try {
            while(rs.next()) {
                category = new Category();
                category.setIdCategory(rs.getInt("idCategory"));
                category.setName(rs.getString("Name"));
                category.setArticleType(Category.Type.valueOf(rs.getString("Type")));
                categories.add(category);
            }
            return categories;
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
    public int add(Category category) {
        String sql = "INSERT INTO Category (Name, Type) VALUES ('" + category.getName() + "','" + category.getArticleType() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public int removeByName(String name) {
        String sql = "DELETE FROM Category WHERE idCategory = '" + name + "';";

        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public ArrayList<Category> findAllCategoriesForProduct() {
        String sql = "SELECT * FROM Category Where Type = 'PRODUCT';";
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        ArrayList<Category> categories = new ArrayList<>();

        try{
            while(rs.next()){
                category = new Category();
                category.setIdCategory(rs.getInt("idCategory"));
                category.setName(rs.getString("Name"));
                category.setArticleType(Category.Type.valueOf(rs.getString("Type")));
                categories.add(category);
            }
            return categories;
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
    public ArrayList<Category> findAllCategoriesForService() {
        String sql = "SELECT * FROM Category Where Type = 'SERVICE';";
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();
        ArrayList<Category> categories = new ArrayList<>();

        try{
            while(rs.next()){
                category = new Category();
                category.setIdCategory(rs.getInt("idCategory"));
                category.setName(rs.getString("Name"));
                category.setArticleType(Category.Type.valueOf(rs.getString("Type")));
                categories.add(category);
            }
            return categories;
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
