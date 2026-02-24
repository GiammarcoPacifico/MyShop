package Test;

import DAO.CommentDAO;
import DAO.ICommentDAO;
import Model.Comment;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class CommentDAOTest {

    private ICommentDAO commentDAO;

    private Comment comment;

    private ArrayList<Comment> comments;

    private int id;

    @Before
    public void setup() {
        commentDAO = CommentDAO.getInstance();
    }

    @Test
    public void findByIdTest() {
        id = 2;
        comment = commentDAO.findById(id);
        Assert.assertEquals(id, comment.getId());
    }

    @Test
    public void findAllTest() {
        comments = commentDAO.findAll();
        Assert.assertNotNull(comments);
    }

    @Test
    public void findAllByProductIdTest() {
        id = 2;
        comments = commentDAO.findAllByProductId(id);
        Assert.assertNotNull( comments);
    }
}

