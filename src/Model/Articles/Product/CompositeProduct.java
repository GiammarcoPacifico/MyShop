package Model.Articles.Product;

import Model.Articles.Article.IArticle;
import Model.Articles.Article.Article;

import java.sql.Blob;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CompositeProduct extends Article implements IProduct {

    private final List<IArticle> subProducts = new ArrayList<IArticle>();

    public CompositeProduct(String name, float price) {
        super(name, price);
    }

    public CompositeProduct() {
        super();
    }

    public void add(IArticle product){
        subProducts.add(product);
    }

    public void add(List<IArticle> products){
        subProducts.addAll(products);
    }

    @Override
    public String toString() {
        return "CompositeProduct{" +
                "name=" + name +
                ", price='" + price + '\'' +
                ", subProducts=" + subProducts +
                '}';
    }

    public String getNames(){
        String names = "";
        Iterator<IArticle> i = subProducts.iterator();
        while(i.hasNext()){
            IArticle product = i.next();
            names = names + product.getName() + " ";
        }
        return names;
    }

    public String getDescriptions(){
        String descriptions = "";
        Iterator<IArticle> i = subProducts.iterator();
        while(i.hasNext()) {
            IArticle product = i.next();
            descriptions = descriptions + product.getName() + ": " + product.getDescription() + "\n";
        }
        return descriptions;
    }

    public float getPrices(){
        Float p = 0F;

        Iterator<IArticle> i = subProducts.iterator();
        while(i.hasNext()){
            IArticle product = i.next();
            p+= product.getPrice();
        }
        return p;
    }

    @Override
    public Blob getImage() {
        return null;
    }

    @Override
    public void setImage(Blob image) {

    }
}
