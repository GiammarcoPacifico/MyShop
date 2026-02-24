package Business.FactoryMethod;


import Model.Users.Customer;

public abstract class Notification {
    private String msg;
    private Customer customer;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public abstract boolean sendNotification();

}
