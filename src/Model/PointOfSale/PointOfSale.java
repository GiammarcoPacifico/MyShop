package Model.PointOfSale;

import Model.Users.Manager;

public class PointOfSale {

    private int id;
    private String name;
    private String city;
    private String address;
    private Manager manager;

    public PointOfSale() {
    }

    public PointOfSale(String name, String city, String address, Manager manager) {
        this.name = name;
        this.city = city;
        this.address = address;
        this.manager = manager;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "PointOfSale{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", address='" + address + '\'' +
                ", manager=" + manager +
                '}';
    }
}
