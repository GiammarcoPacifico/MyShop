package DAO;

import Business.CartEntry;
import Model.Order;
import Model.OrderEntry;

import java.util.ArrayList;

public interface IOrderEntryDAO {

    ArrayList<OrderEntry> findAllByIdOrder(int idOrder);
    int attachEntryToOrder(Order order, CartEntry cartEntry);
}
