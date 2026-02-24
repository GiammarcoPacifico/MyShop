package Business;

import DAO.IInventoryDAO;
import DAO.InventoryDAO;
import Model.Articles.Article.IArticle;
import Model.PointOfSale.Inventory;
import Model.PointOfSale.PointOfSale;

import javax.swing.*;

public class IncreaseInventoryQuantityBusiness {

    IArticle article;

    PointOfSale pointOfSale;

    int quantity;

    public IncreaseInventoryQuantityBusiness(IArticle article, PointOfSale pointOfSale, JTextField quantityField) {
        this.article = article;
        this.pointOfSale = pointOfSale;
        this.quantity = Integer.parseInt(quantityField.getText());

    }

    public void execute() {
        IInventoryDAO inventoryDAO = InventoryDAO.getInstance();
        Inventory inventory = inventoryDAO.findInventoryByIdProductAndIdPointOfSale(article.getIdArticle(), pointOfSale.getId());
        if (inventoryDAO.increaseQuantity(inventory, quantity) == 1) {
            JOptionPane.showMessageDialog(null,"Quantity Incresed");
        }
    }
}
