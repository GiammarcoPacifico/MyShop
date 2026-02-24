package Business;

import Model.Articles.Article.IArticle;
import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;

public class ShoppingCart {

    private static ShoppingCart instance = new ShoppingCart();

    private ArrayList<CartEntry> entries;

    private Customer customer;

    private PointOfSale pointOfSale;

    private Date date;

    private ShoppingCart() {
        this.entries = new ArrayList<>();
        this.customer = (Customer) SessionManager.getSession().get(SessionManager.LOGGED_USER);
        date = Date.from(Instant.now());
    }

    public static synchronized ShoppingCart getInstance() {
        if (instance == null) {
            instance = new ShoppingCart();
        }
        return instance;
    }



    public static void deleteSession() {
        instance = null;
    }

    public void clear() {
        entries.clear();
        pointOfSale = null;
    }

    public void addArticle(CartEntry newCartEntry) {

        for (CartEntry entry: entries) {
            if (entry.getArticle().getIdArticle() == newCartEntry.getArticle().getIdArticle()) {
                entry.addQuantity(newCartEntry.getQuantity());
                return;
            }
        }
        entries.add(newCartEntry);
    }

    public void addArticle(ArrayList<CartEntry> newCartEntries) {
        for (CartEntry entry: newCartEntries) {
            addArticle(entry);
        }
    }

    public float getTotalPrice() {

        float total = 0f;
        for (CartEntry entry: entries) {
            total += (entry.quantity * entry.getArticle().getPrice());
        }
        return total;
    }

    public int getTotalQuantityOfArticles() {
        return entries.stream().map(CartEntry::getQuantity).reduce(0, Integer::sum);
    }

    public void removeArticle(IArticle article) {
        entries.removeIf(e -> e.getArticle().getIdArticle() == article.getIdArticle());
    }

    public ArrayList<CartEntry> getEntries() {
        return entries;
    }

    @Override
    public String toString() {
        return "ShoppingCart{" + "entries=\n" + entries + "\n price=" + getTotalPrice() + " date=" + date + " " + customer.getUsername() + "}";
    }

    public Customer getCustomer() {
        return customer;
    }

    public CartEntry getSpecificEntry(IArticle article) {
        for (CartEntry cartEntry : entries) {
            if (cartEntry.getArticle().getIdArticle() == article.getIdArticle()) {
                return cartEntry;
            }
        }
        return null;
    }

    public Date getDate() {
        return date;
    }

    public PointOfSale getPointOfSale() {
        return pointOfSale;
    }

    public void setPointOfSale(PointOfSale pointOfSale) {
        this.pointOfSale = pointOfSale;
    }
}
