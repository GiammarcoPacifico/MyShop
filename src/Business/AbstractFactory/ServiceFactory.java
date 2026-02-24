package Business.AbstractFactory;

import Model.Articles.Article.IArticle;
import Model.Articles.Service.Service;

public class ServiceFactory implements AbstractFactory {
    @Override
    public IArticle makeArticle() {
        return new Service();
    }
}
