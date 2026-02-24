package Business.AbstractFactory;

import Model.Articles.Article.IArticle;
import Model.Articles.Product.CompositeProduct;

public class CompositeProductFactory implements AbstractFactory {
    @Override
    public IArticle makeArticle() {
        return new CompositeProduct();
    }
}
