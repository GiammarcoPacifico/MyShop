package Model.Users;

public class Manager extends User {

    private float salary;

    public Manager(){

    }

    public Manager(int id, Float salary) {
        super(id);
        this.salary = salary;
    }

    public Manager(int id, String username, String password, String email, Float salary) {
        super(id, username, password, email);
        this.salary = salary;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

}