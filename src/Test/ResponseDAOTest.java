package Test;

import DAO.CommentDAO;
import DAO.ICommentDAO;
import DAO.IResponseDAO;
import DAO.ResponseDAO;
import Model.Comment;
import Model.Response;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class ResponseDAOTest {

    private IResponseDAO responseDAO;
    private ICommentDAO commentDAO;
    private Response response;
    private ArrayList<Response> responses;
    private Comment comment;
    private int id;

    @Before
    public void setup(){
        responseDAO = ResponseDAO.getInstance();
        commentDAO = CommentDAO.getInstance();
    }

    @Test
    public void findByIdTest() {
        id = 1;
        response = responseDAO.findById(id);
        Assert.assertNotNull(response);
    }

    @Test
    public void findAllTest() {
        responses = responseDAO.findAll();
        Assert.assertNotNull(responses);
    }

    @Test
    public void findAllAnswerOfACommentTest() {
        id = 2;
        comment = commentDAO.findById(id);
        responses = responseDAO.findAllAnswerOfAComment(comment.getId());
        Assert.assertNotNull(responses);
    }

}
