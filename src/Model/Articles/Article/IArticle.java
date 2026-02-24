package Model.Articles.Article;

import Model.Articles.Supplier;

public interface IArticle {
    int getIdArticle();
    String getName();
    String getDescription();
    float getPrice();
    Category getCategory();
    Supplier getSupplier();
    void setIdArticle(int idArticle);
    void setName(String name);
    void setDescription(String description);
    void setPrice(float price);
    void setCategory(Category category);
    void setSupplier(Supplier supplier);
}
