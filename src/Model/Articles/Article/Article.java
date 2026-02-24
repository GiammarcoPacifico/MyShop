package Model.Articles.Article;

import Model.Articles.Supplier;

public class Article implements IArticle {

    private static final int MAX_LENGHT = 255;
    protected int idArticle;
    protected String name;
    protected String description;
    protected float price;
    protected Category category;
    protected Supplier supplier;

    public Article() {
    }

    public Article(String name, float price){
        this.name = name;
        this.price = price;
    }

    public Article(String name, String description, float price, Category category, Supplier supplier) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.supplier = supplier;
    }

    @Override
    public int getIdArticle() {
        return this.idArticle;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getDescription() {
        return this.description;
    }

    @Override
    public float getPrice() {
        return this.price;
    }

    @Override
    public void setIdArticle(int idArticle) {
        this.idArticle = idArticle;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void setDescription(String description) {
        if(description.length() > MAX_LENGHT){
            this.description = "Descrizione troppo lunga";
        } else {
            this.description = description;
        }
    }

    @Override
    public void setPrice(float price) {
        this.price = price;
    }

    @Override
    public Category getCategory() {
        return category;
    }

    @Override
    public Supplier getSupplier() {
        return supplier;
    }

    @Override
    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    @Override
    public String toString() {
        return "Article{" +
                "idArticle=" + idArticle +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                ", category=" + category +
                ", supplier=" + supplier +
                '}';
    }
}
