package DAO;

import Model.Articles.Article.Category;

import java.util.ArrayList;

public interface ICategoryDAO {
    Category findByName(String name);
    Category findById(int id);
    ArrayList<Category> findAll();
    int add(Category category);
    int removeByName(String name);
    ArrayList<Category> findAllCategoriesForProduct();
    ArrayList<Category> findAllCategoriesForService();
}
