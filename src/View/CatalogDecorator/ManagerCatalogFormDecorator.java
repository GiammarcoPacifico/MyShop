package View.CatalogDecorator;

import Business.IncreaseInventoryQuantityBusiness;
import Business.SessionManager;
import DAO.*;
import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import Model.PointOfSale.Inventory;
import Model.PointOfSale.PointOfSale;
import Model.Users.Manager;
import View.Panel.MainFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ManagerCatalogFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    ManagerCatalogModel tableModel;

    PointOfSale pointOfSale;

    JTable table;

    JTextField quantityField;

    public ManagerCatalogFormDecorator(TableForm tableForm, MainFrame frame) {
        this.tableForm = tableForm;
        this.frame = frame;

        IInventoryDAO inventoryDAO = InventoryDAO.getInstance();

        Manager manager = (Manager) SessionManager.getSession().get(SessionManager.LOGGED_USER);

        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        pointOfSale = pointOfSaleDAO.findByManagerId(manager.getId());

        List<InventoryRow> rows = new ArrayList<>();

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        ArrayList<IProduct> products = articleDAO.findAllProductsInInventory(pointOfSale.getId());

        for (IProduct product: products) {
            InventoryRow row = new InventoryRow();
            Inventory inventory = inventoryDAO.findInventoryByIdProductAndIdPointOfSale(product.getIdArticle(), pointOfSale.getId());

            row.setIdProduct(product.getIdArticle());
            row.setNameProduct(product.getName());
            row.setPriceProduct(product.getPrice());
            row.setQuantity(inventory.getQuantity());
            row.setLane(inventory.getLane());
            row.setShelf(String.valueOf(inventory.getShelf()));
            row.setType("PRODUCT");
            rows.add(row);
        }

        ArrayList<IArticle> services = articleDAO.findAllServicesProvidedByAPointOfSale(pointOfSale.getId());

        for (IArticle service : services) {
            InventoryRow row = new InventoryRow();

            row.setIdProduct(service.getIdArticle());
            row.setNameProduct(service.getName());
            row.setPriceProduct(service.getPrice());
            row.setLane("-");
            row.setShelf("-");
            row.setQuantity(1);
            row.setType("SERVICE");
            rows.add(row);
        }


        tableModel = new ManagerCatalogModel(rows);
    }

    @Override
    public Map<String, JTable> getTables() {
        tables.putAll(this.tableForm.tables);

        table = new JTable(tableModel);

        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tableModel.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        tables.put("ManagerCatalogTable", table);

        return tables;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        JLabel quantityLabel = new JLabel("Quantity: ");
        labels.put("QuantityLabel", quantityLabel);

        JLabel infoLabel = new JLabel("<html><h3><b>Change the quantity of products in your point of sale!</b></h3></html>");
        labels.put("InfoLabel", infoLabel);

        return labels;
    }

    @Override
    public Map<String, JTextField> getFields() {
        fields.putAll(this.tableForm.fields);

        quantityField = new JTextField(4);
        quantityField.setText("1");

        fields.put("QuantityField", quantityField);

        return fields;
    }

    @Override
    public Map<String, JButton> getButtons() {
        buttons.putAll(this.tableForm.getButtons());

        JButton addQuantityButton = new JButton("Add Quantity");
        JButton reduceQuantityButton = new JButton("Reduce Quantity");

        addQuantityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                ManagerCatalogModel tModel = (ManagerCatalogModel) table.getModel();
                InventoryRow selectInventoryRow = tModel.getRows().get(selectedRow);

                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IArticle article = articleDAO.findById(selectInventoryRow.getIdProduct());
                if (articleDAO.isProduct(article.getName()) && Integer.parseInt(quantityField.getText()) > 0) {
                    IncreaseInventoryQuantityBusiness increaseInventoryQuantityBusiness = new IncreaseInventoryQuantityBusiness(article, pointOfSale, quantityField);
                    increaseInventoryQuantityBusiness.execute();

                } else {
                    JOptionPane.showMessageDialog(null, "Select a product please");
                }

                frame.showManagerCatalog();
            }
        });

        buttons.put("AddQuantityButton", addQuantityButton);

        return buttons;
    }
}
