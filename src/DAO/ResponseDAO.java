package DAO;

import DbInterface.Command.DbOperationExecutor;
import DbInterface.Command.IDbOperation;
import DbInterface.Command.ReadOperation;
import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Product.IProduct;
import Model.Comment;
import Model.Users.Manager;
import Model.Response;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ResponseDAO implements IResponseDAO {
    private static ResponseDAO instance = new ResponseDAO();
    private Response response;
    private static IDbConnection conn;
    private static ResultSet rs;

    private ResponseDAO() {
        response = null;
        conn = null;
        rs = null;
    }

    public static ResponseDAO getInstance() {
        return instance;
    }

    @Override
    public Response findById(int id) {
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        String sql = "SELECT * FROM Response WHERE idResponse = '" + id + "';";
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();

        try {
            rs.next();
            if (rs.getRow() == 1) {
                response = new Response();
                response.setId(rs.getInt("IdResponse"));
                response.setContent(rs.getString("Content"));
                response.setDate(rs.getDate("Date"));

                int idManager = rs.getInt("idManager");
                IUserDAO userDAO = UserDAO.getInstance();
                Manager manager = userDAO.findManagerById(idManager);
                response.setManager(manager);

                int idComment = rs.getInt("idComment");
                ICommentDAO commentDAO = CommentDAO.getInstance();
                Comment comment = commentDAO.findById(idComment);
                response.setComment(comment);

                int idProduct = rs.getInt("idArticle");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IProduct product = articleDAO.findProductById(idProduct);
                response.setArticle(product);
                return response;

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
    public ArrayList<Response> findAll() {
        String sql = "SELECT * FROM Response;";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Response> responses = new ArrayList<>();

        try {
            while (rs.next()) {
                response = new Response();
                response.setId(rs.getInt("IdResponse"));
                response.setContent(rs.getString("Content"));
                response.setDate(rs.getDate("Date"));

                int idManager = rs.getInt("idManager");
                IUserDAO userDAO = UserDAO.getInstance();
                Manager manager = userDAO.findManagerById(idManager);
                response.setManager(manager);

                int idComment = rs.getInt("idComment");
                ICommentDAO commentDAO = CommentDAO.getInstance();
                Comment comment = commentDAO.findById(idComment);
                response.setComment(comment);

                int idProduct = rs.getInt("idArticle");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IProduct product = articleDAO.findProductById(idProduct);
                response.setArticle(product);
                responses.add(response);
            }
            return responses;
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
    public ArrayList<Response> findAllAnswerOfAComment(int idSQLComment) {
        String sql = "SELECT idResponse, R.Content, R.Date, idManager, R.idComment, R.idArticle FROM Response AS R INNER JOIN Comment AS C ON R.idComment = C.idComment AND R.idArticle = C.idArticle WHERE C.idComment = '" + idSQLComment + "' ORDER BY idResponse ASC ;";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Response> responses = new ArrayList<>();

        try {
            while (rs.next()) {
                response = new Response();
                response.setId(rs.getInt("IdResponse"));
                response.setContent(rs.getString("Content"));
                response.setDate(rs.getDate("Date"));

                int idManager = rs.getInt("idManager");
                IUserDAO userDAO = UserDAO.getInstance();
                Manager manager = userDAO.findManagerById(idManager);
                response.setManager(manager);

                int idComment = rs.getInt("idComment");
                ICommentDAO commentDAO = CommentDAO.getInstance();
                Comment comment = commentDAO.findById(idComment);
                response.setComment(comment);

                int idProduct = rs.getInt("idArticle");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IProduct product = articleDAO.findProductById(idProduct);
                response.setArticle(product);
                responses.add(response);
            }
            return responses;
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