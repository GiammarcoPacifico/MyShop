package View.CatalogDecorator;


import DAO.*;

import Model.Articles.Product.IProduct;
import Model.Collocation;
import Model.PointOfSale.Inventory;
import Model.PointOfSale.PointOfSale;
import View.Panel.MainFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AdminProductTableFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    AdminCatalogProductModel tableModel;

    PointOfSale pointOfSale;

    public AdminProductTableFormDecorator(TableForm tableForm, MainFrame frame, String pointOfSaleName) {
        this.tableForm = tableForm;
        this.frame = frame;

        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        pointOfSale = pointOfSaleDAO.findByName(pointOfSaleName);

        List<CatalogRow> rows = new ArrayList<>();

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        ArrayList<IProduct> products = articleDAO.findAllProductsNotInInventory(pointOfSale.getId());

        for (IProduct prodotto: products) {
            CatalogRow row = new CatalogRow();
            row.setIdArticle(prodotto.getIdArticle());
            row.setArticleName(prodotto.getName());
            row.setArticlePrice(prodotto.getPrice());
            row.setImage(prodotto.getImage());
            rows.add(row);
        }
        tableModel = new AdminCatalogProductModel(rows);
    }

    @Override
    public Map<String, JTable> getTables() {
        tables.putAll(this.tableForm.tables);

        JTable table = new JTable(tableModel);

        table.setRowHeight(80);
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for(int i = 0; i < tableModel.getColumnCount(); i++) {
            if (i == 2 || i == 5) continue;
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        tables.put("AdminProductCatalogTable", table);

        return tables;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        JLabel infoLabel = new JLabel("<html><h3><b>Select the product you would like to add to the inventory!</b></h3></html>");
        labels.put("InfoLabel", infoLabel);

        return labels;
    }

    @Override
    public Map<String, JTextField> getFields() {
        fields.putAll(this.tableForm.fields);

        JLabel infoLabel = new JLabel("<html><h3><b>Select the products you would like to add to the inventory!</b></h3></html>");
        labels.put("InfoLabel", infoLabel);

        return fields;
    }

    @Override
    public Map<String, JButton> getButtons() {
        buttons.putAll(this.tableForm.getButtons());

        JButton addToInventory = new JButton("Add to the Catalog");
        addToInventory.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuffer message = new StringBuffer();
                Map<Integer, Collocation> selectedRows = tableModel.getSelectedProduct();
                if (!selectedRows.isEmpty()) {
                    selectedRows.forEach((idProduct, collocation) -> {

                        IArticleDAO articleDAO = ArticleDAO.getInstance();
                        IProduct product = articleDAO.findProductById(idProduct);

                        IInventoryDAO inventoryDAO = InventoryDAO.getInstance();
                        Inventory inventory = new Inventory(1, pointOfSale, product, collocation.getLane(), collocation.getShelf());
                        if (inventoryDAO.add(inventory) == 1) {
                            message.append(product.getName() + " ,Price: "+ product.getPrice() + ", Lane: " + collocation.getLane() + ", Shelf: " + collocation.getShelf() + "; Added\n");
                        } else {
                            message.append("Inventory not Added");
                        }
                    });
                    JOptionPane.showMessageDialog(null, message);
                    frame.showInsertCatalog(pointOfSale.getName(), "Product");
                    return;
                }
                JOptionPane.showMessageDialog(null, "Please select something!");

            }
        });

        buttons.put("AddToInventory", addToInventory);

        return buttons;
    }
}
