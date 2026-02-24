package Test;

import DAO.CategoryDAO;
import DAO.ICategoryDAO;
import Model.Articles.Article.Category;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class CategoryDAOTest {

    private ICategoryDAO categoryDAO;

    private Category category;

    private ArrayList<Category> categories;

    private int id;

    private String name;

    @Before
    public void setup() {
        categoryDAO = CategoryDAO.getInstance();
    }

    @Test
    public void findByNameTest() {
        name = "Giardino";
        category = categoryDAO.findByName(name);
        Assert.assertEquals(name, category.getName());
    }

    @Test
    public void findByIdTest() {
        id = 8;
        category = categoryDAO.findById(id);
        Assert.assertEquals(id, category.getIdCategory());
    }

    @Test
    public void findAllTest() {
        categories = categoryDAO.findAll();
        Assert.assertNotNull(categories);
    }

    @Test
    public void addTest() {
        name = "Tecnologia";
        category = new Category(name, Category.Type.PRODUCT);
        Assert.assertEquals(1, categoryDAO.add(category));
    }

    @Test
    public void removeByNameTest() {
        name = "Tecnologia";
        Assert.assertEquals(1, categoryDAO.removeByName(name));
    }

    @Test
    public void findAllCategoriesForProductTest() {
        Assert.assertNotNull(categoryDAO.findAllCategoriesForProduct());
    }

    @Test
    public void findAllCategoriesForServiceTest() {
        Assert.assertNotNull(categoryDAO.findAllCategoriesForService());
    }

}