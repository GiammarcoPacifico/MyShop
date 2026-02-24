package Business;

import Model.Articles.Article.IArticle;

public class CartEntry {

    IArticle article;

    int quantity;

    public CartEntry(IArticle article, int quantity) {
        this.article = article;
        this.quantity = quantity;
    }

    public IArticle getArticle() {
        return article;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int otherQuantity) {
        quantity += otherQuantity;
    }

    public void subtractQuantity(int otherQuantity) {
        quantity -= otherQuantity;
        if (quantity < 0) {
            quantity = 0;
        }
    }

    @Override
    public String toString() {
        return "\nCartEntry{" +
                "article=" + article +
                ", quantity=" + quantity + "}";
    }
}
