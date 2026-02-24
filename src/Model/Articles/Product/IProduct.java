package Model.Articles.Product;

import Model.Articles.Article.IArticle;

import java.sql.Blob;

public interface IProduct extends IArticle {
    Blob getImage();

    void setImage(Blob image);

}
