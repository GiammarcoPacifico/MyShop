package Model.Articles;

public class Supplier {
    private int idSupplier;
    private String name;
    private String web;
    private String city;
    private String address;

    public Supplier() {
    }

    public Supplier(String name, String web, String city, String address) {
        this.name = name;
        this.web = web;
        this.city = city;
        this.address = address;
    }

    public int getIdSupplier() {
        return idSupplier;
    }

    public void setidSupplier(int idSupplier) {
        this.idSupplier = idSupplier;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWeb() {
        return web;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Supplier{" +
                "idSupplier=" + idSupplier +
                ", name='" + name + '\'' +
                ", web='" + web + '\'' +
                ", city='" + city + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
