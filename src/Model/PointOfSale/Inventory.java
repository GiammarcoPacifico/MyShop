package Model.PointOfSale;

import Model.Articles.Product.IProduct;
import Model.Articles.Product.Product;

public class Inventory {
    private int idInventory;

    private int quantity;

    private PointOfSale pointOfSale;

    private IProduct product;

    private String lane;

    private int shelf;

    public Inventory() {
    }

    public Inventory(int quantity, PointOfSale pointOfSale, IProduct product, String lane, int shelf) {
        this.quantity = quantity;
        this.pointOfSale = pointOfSale;
        this.product = product;
        this.lane = lane;
        this.shelf = shelf;
    }

    public int getIdInventory() {
        return idInventory;
    }

    public void setIdInventory(int idInventory) {
        this.idInventory = idInventory;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public PointOfSale getPointOfSale() {
        return pointOfSale;
    }

    public void setPointOfSale(PointOfSale pointOfSale) {
        this.pointOfSale = pointOfSale;
    }

    public IProduct getProduct() {
        return product;
    }

    public void setProduct(IProduct product) {
        this.product = product;
    }

    public String getLane() {
        return lane;
    }

    public void setLane(String lane) {
        this.lane = lane;
    }

    public int getShelf() {
        return shelf;
    }

    public void setShelf(int shelf) {
        this.shelf = shelf;
    }

    @Override
    public String toString() {
        return "Inventory{" +
                "idInventory=" + idInventory +
                ", quantity=" + quantity +
                ", pointOfSale=" + pointOfSale +
                ", product=" + product +
                ", lane='" + lane + '\'' +
                ", shelf=" + shelf +
                '}';
    }
}