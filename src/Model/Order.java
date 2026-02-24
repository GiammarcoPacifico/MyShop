package Model;

import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;

public class Order {

    public enum Status {PAYED, NOT_PAYED}
    private int idOrder;
    private Customer customer;

    private PointOfSale pointOfSale;
    private Status status;
    private Date date;


    public Order() {
        date = Date.from(Instant.now());
        status = Status.NOT_PAYED;
    }

    public Order(int idOrder, Customer customer, PointOfSale pointOfSale, Date date, ArrayList<OrderEntry> entries) {
        this.idOrder = idOrder;
        this.customer = customer;
        this.pointOfSale = pointOfSale;
        this.date = date;
    }

    public int getIdOrder() {
        return idOrder;
    }

    public void setIdOrder(int idOrder) {
        this.idOrder = idOrder;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public PointOfSale getPointOfSale() {
        return pointOfSale;
    }

    public void setPointOfSale(PointOfSale pointOfSale) {
        this.pointOfSale = pointOfSale;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Status getState() {
        return status;
    }

    public void setState(Status status) {
        this.status = status;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }


}
