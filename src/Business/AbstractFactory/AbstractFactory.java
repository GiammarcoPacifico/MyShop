package Business.AbstractFactory;

import Model.Articles.Article.IArticle;

public interface AbstractFactory {
    IArticle makeArticle();
}
