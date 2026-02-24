package Model.PointOfSale;

import Model.Users.Customer;

import java.util.Date;

public class Registration {

    private int idRegistration;

    private PointOfSale pointOfSale;
    private Customer customer;
    private Date date;

    public Registration() {
    }

    public Registration(PointOfSale pointOfSale, Customer customer, Date date) {
        this.pointOfSale = pointOfSale;
        this.customer = customer;
        this.date = date;
    }

    public int getIdRegistration() {
        return idRegistration;
    }

    public void setIdRegistration(int idRegistration) {
        this.idRegistration = idRegistration;
    }

    public PointOfSale getPointOfSale() {
        return pointOfSale;
    }

    public void setPointOfSale(PointOfSale pointOfSale) {
        this.pointOfSale = pointOfSale;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Registration{" +
                "idRegistration=" + idRegistration +
                ", pointOfSale=" + pointOfSale +
                ", customer=" + customer +
                ", date=" + date +
                '}';
    }
}
