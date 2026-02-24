package DAO;

import Model.Order;
import Model.Users.Customer;

import java.util.ArrayList;

public interface IOrderDAO {
    Order findById(int id);

    ArrayList<Order> findAll();

    Order findLastOrderByCustomer(Customer customer);

    int addOrder(Customer customer);

    ArrayList<Order> findAllByCustomer(Customer customer);
}
