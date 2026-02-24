package Model;

import Model.Articles.Article.IArticle;

public class OrderEntry {

    private int idOrderDetail;

    private Order order;

    private IArticle article;

    private int quantity;

    public OrderEntry() {
    }

    public OrderEntry(int idOrderDetail, Order order, IArticle article, int quantity) {
        this.idOrderDetail = idOrderDetail;
        this.order = order;
        this.article = article;
        this.quantity = quantity;
    }

    public int getIdOrderDetail() {
        return idOrderDetail;
    }

    public void setIdOrderDetail(int idOrderDetail) {
        this.idOrderDetail = idOrderDetail;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public IArticle getArticle() {
        return article;
    }

    public void setArticle(IArticle article) {
        this.article = article;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "OrderEntry{" +
                "idOrderDetail=" + idOrderDetail +
                ", order=" + order +
                ", article=" + article +
                ", quantity=" + quantity +
                '}';
    }
}
