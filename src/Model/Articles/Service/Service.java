package Model.Articles.Service;

import Model.Articles.Article.Category;
import Model.Articles.Article.IArticle;
import Model.Articles.Article.Article;
import Model.Articles.Supplier;

public class Service extends Article implements IArticle {

    public Service(){
    }

    public Service(String name, String description, float price, Category category, Supplier supplier) {
        super(name, description, price, category, supplier);
    }
}