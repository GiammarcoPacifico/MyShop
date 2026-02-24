package Test;

import Business.CartEntry;
import DAO.*;
import Model.Articles.Article.IArticle;
import Model.Order;
import Model.OrderEntry;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

import java.util.ArrayList;

public class OrderEntryDAOTest {

    private IOrderDAO orderDAO;
    private IOrderEntryDAO orderEntryDAO;
    private IArticleDAO articleDAO;
    private int id;
    private int idArticle;
    private int idOrder;
    private Order order;
    private ArrayList<OrderEntry> orderEntries;
    private IArticle article;
    private CartEntry cartEntry;

    @Before
    public void setup() {
        orderDAO = OrderDAO.getInstance();
        orderEntryDAO = OrderEntryDAO.getInstance();
        articleDAO = ArticleDAO.getInstance();
    }

    @Test
    public void findAllByIdOrderTest() {
        idOrder = 10;
        order = orderDAO.findById(idOrder);
        orderEntries = orderEntryDAO.findAllByIdOrder(order.getIdOrder());
        Assert.assertNotNull(orderEntries);
    }

    @Test
    public void attachEntryToOrder() {
        idArticle = 13;
        article = articleDAO.findById(idArticle);
        cartEntry = new CartEntry(article, 5);
        idOrder = 10;
        order = orderDAO.findById(idOrder);
        Assert.assertEquals(1, orderEntryDAO.attachEntryToOrder(order, cartEntry));
    }

}

