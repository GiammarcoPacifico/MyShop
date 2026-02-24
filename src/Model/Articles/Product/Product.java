package Model.Articles.Product;

import Model.Articles.Article.Article;
import Model.Articles.Article.Category;
import Model.Articles.Supplier;

import java.sql.Blob;

public class Product extends Article implements IProduct {

    private Blob image;

    public Product(){

    }

    public Product(int idArticle, Blob image){
        this.idArticle = idArticle;
        this.image = image;
    }

    public Product(String name, String description, float price, Category category, Supplier supplier, Blob image) {
        super(name, description, price, category, supplier);
        this.image = image;
    }

    @Override
    public Blob getImage() {
        return image;
    }

    @Override
    public void setImage(Blob image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return "Product{" +
                "image=" + image +
                ", idArticle=" + idArticle +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", category=" + category +
                ", supplier=" + supplier +
                '}';
    }
}
