package DAO;

import Model.PointOfSale.Inventory;


import java.util.ArrayList;

public interface IInventoryDAO {
    Inventory findInventoryById(int id);
    ArrayList<Inventory> findAll();
    int add(Inventory inventory);
    int removeByIdInventory(int id);

    int removeByIdProduct(int id);

    boolean inventoryExists(int id);
    ArrayList<Inventory> findAllInvetoriesByIdPOS(int idPointOfSale);
    Inventory findInventoryByIdProductAndIdPointOfSale(int idArticle, int idPointOfSale);
    int increaseQuantity(Inventory inventory, int newQuantity);
    int decreaseQuantity(Inventory inventory, int quantityToSubtract);
}
