package DAO;

import DbInterface.Command.DbOperationExecutor;
import DbInterface.Command.IDbOperation;
import DbInterface.Command.ReadOperation;
import DbInterface.DbConnection;
import DbInterface.IDbConnection;
import Model.Articles.Article.Article;
import Model.Articles.Article.IArticle;
import Model.Users.Customer;
import Model.Comment;
import Model.Articles.Product.Product;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;

public class CommentDAO implements ICommentDAO {
    private static CommentDAO instance = new CommentDAO();
    private Comment comment;
    private static IDbConnection conn;
    private static ResultSet rs;

    private final String pattern = "yyyy-MM-dd";

    private SimpleDateFormat simpleDateFormat;

    private CommentDAO() {
        comment = null;
        conn = null;
        rs = null;
        simpleDateFormat = new SimpleDateFormat(pattern);
    }

    public static CommentDAO getInstance() { return instance; }

    @Override
    public Comment findById(int id) {
        conn = DbConnection.getInstance();
        DbOperationExecutor executor = new DbOperationExecutor();
        String sql = "SELECT * FROM Comment WHERE idComment = '" + id + "';";
        IDbOperation readOp = new ReadOperation(sql);
        rs = executor.executeOperation(readOp).getResultSet();

        try {
            rs.next();
            if (rs.getRow() == 1) {
                comment = new Comment();
                comment.setId(rs.getInt("IdComment"));
                comment.setContent(rs.getString("Content"));
                comment.setDate(rs.getDate("Date"));
                comment.setScore(Comment.ScoreValue.valueOf(rs.getString("Score")));

                int idCustomer = rs.getInt("idCustomer");
                IUserDAO userDAO = UserDAO.getInstance();
                Customer customer = userDAO.findCustomerById(idCustomer);
                comment.setCustomer(customer);

                int idArticle = rs.getInt("idArticle");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IArticle article = articleDAO.findById(idArticle);
                comment.setArticle(article);

                return comment;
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
    public ArrayList<Comment> findAll() {
        String sql = "SELECT * FROM Comment;";

        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Comment> comments = new ArrayList<>();

        try {
            while (rs.next()) {
                comment = new Comment();
                comment.setId(rs.getInt("IdComment"));
                comment.setContent(rs.getString("Content"));
                comment.setDate(rs.getDate("Date"));
                comment.setScore(Comment.ScoreValue.valueOf(rs.getString("Score")));

                int idCustomer = rs.getInt("idCustomer");
                IUserDAO userDAO = UserDAO.getInstance();
                Customer customer = userDAO.findCustomerById(idCustomer);
                comment.setCustomer(customer);

                int idArticle = rs.getInt("idArticle");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IArticle article = articleDAO.findById(idArticle);
                comment.setArticle(article);

                comments.add(comment);
            }
            return comments;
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

    public int add(Comment comment){
        String sql = "INSERT INTO Comment (Content, Date, Score, idCustomer, idArticle) VALUES ('" + comment.getContent() + "','" + simpleDateFormat.format(comment.getDate()) + "','" + comment.getScore() + "','" + comment.getCustomer().getId() + "','" + comment.getArticle().getIdArticle() + "');";
        conn = DbConnection.getInstance();
        int rowCount = conn.executeUpdate(sql);
        conn.close();
        return rowCount;
    }

    @Override
    public ArrayList<Comment> findAllByProductId(int id) {
        String sql = "SELECT * FROM Comment WHERE idArticle = '" + id + "';";
        conn = DbConnection.getInstance();
        rs = conn.executeQuery(sql);
        ArrayList<Comment> comments = new ArrayList<>();

        try {
            while (rs.next()) {
                comment = new Comment();
                comment.setId(rs.getInt("IdComment"));
                comment.setContent(rs.getString("Content"));
                comment.setDate(rs.getDate("Date"));
                comment.setScore(Comment.ScoreValue.valueOf(rs.getString("Score")));

                int idCustomer = rs.getInt("idCustomer");
                IUserDAO utenteDAO = UserDAO.getInstance();
                Customer customer = utenteDAO.findCustomerById(idCustomer);
                comment.setCustomer(customer);

                int idArticle = rs.getInt("idArticle");
                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IArticle article = articleDAO.findProductById(idArticle);
                comment.setArticle(article);

                comments.add(comment);
            }
            return comments;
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
