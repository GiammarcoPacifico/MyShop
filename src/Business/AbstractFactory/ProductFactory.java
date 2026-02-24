package Business.AbstractFactory;

import Model.Articles.Article.IArticle;
import Model.Articles.Product.Product;

public class ProductFactory implements AbstractFactory {

    @Override
    public IArticle makeArticle() {
        return new Product();
    }
}
