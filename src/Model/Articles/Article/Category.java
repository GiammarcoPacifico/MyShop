package Model.Articles.Article;

public class Category {
    public enum Type {PRODUCT, SERVICE}
    private int idCategory;
    private String name;
    private Type articleType;

    public Category() {
        name = "";
        articleType = null;
    }

    public Category(String name, Type articleType) {
        this.name = name;
        this.articleType = articleType;
    }

    public int getIdCategory() {
        return idCategory;
    }

    public void setIdCategory(int idCategory) {
        this.idCategory = idCategory;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Type getArticleType() {
        return articleType;
    }

    public void setArticleType(Type articleType) {
        this.articleType = articleType;
    }

    @Override
    public String toString() {
        return "Category{" +
                "idCategory=" + idCategory +
                ", name='" + name + '\'' +
                ", articleType=" + articleType +
                '}';
    }
}
