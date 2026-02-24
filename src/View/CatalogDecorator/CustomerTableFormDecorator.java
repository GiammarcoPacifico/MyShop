package View.CatalogDecorator;

import DAO.*;
import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import Business.CartEntry;
import Business.ShoppingCart;
import Model.PointOfSale.Inventory;
import Model.PointOfSale.PointOfSale;
import View.Panel.MainFrame;

import javax.imageio.ImageIO;
import javax.sql.rowset.serial.SerialBlob;
import javax.sql.rowset.serial.SerialException;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CustomerTableFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    CustomerCatalogModel tableModel;

    PointOfSale pointOfSale;

    IInventoryDAO inventoryDAO = InventoryDAO.getInstance();
    IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
    IArticleDAO articleDAO = ArticleDAO.getInstance();

    public CustomerTableFormDecorator(TableForm tableForm, MainFrame frame, String pointOfSaleName) {
        this.tableForm = tableForm;
        this.frame = frame;

        pointOfSale = pointOfSaleDAO.findByName(pointOfSaleName);

        if (ShoppingCart.getInstance().getPointOfSale() != null) {
            if (ShoppingCart.getInstance().getPointOfSale().getId() != pointOfSale.getId()) {
                ShoppingCart.getInstance().clear();
                ShoppingCart.getInstance().setPointOfSale(pointOfSale);
            }
        } else {
            ShoppingCart.getInstance().setPointOfSale(pointOfSale);
        }

        List<CatalogRow> rows = new ArrayList<>();

        ArrayList<IProduct> products = articleDAO.findAllProductsInInventory(pointOfSale.getId());
        ArrayList<IArticle> services = articleDAO.findAllServicesProvidedByAPointOfSale(pointOfSale.getId());

        String pathname = ".idea/resources/sample_image.png";
        File file = new File(pathname);

        byte[] fileContent = new byte[(int) file.length()];
        FileInputStream inputStream = null;
        Blob blob = null;
        try {
            inputStream = new FileInputStream(file);
            inputStream.read(fileContent);
            blob = new SerialBlob(fileContent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SerialException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        for (IProduct product: products) {
            CatalogRow row = new CatalogRow();
            Inventory inventory = inventoryDAO.findInventoryByIdProductAndIdPointOfSale(product.getIdArticle(), pointOfSale.getId());

            row.setIdArticle(product.getIdArticle());
            row.setArticleName(product.getName());
            row.setArticlePrice(product.getPrice());
            row.setImage(product.getImage());
            row.setAvailability(inventory.getQuantity());
            if(inventory.getQuantity() > 0) {
                rows.add(row);
            }
        }

        for (IArticle service: services) {
            CatalogRow row = new CatalogRow();

            row.setIdArticle(service.getIdArticle());
            row.setArticleName(service.getName());
            row.setArticlePrice(service.getPrice());
            row.setImage(blob);
            row.setAvailability(1);
            rows.add(row);
        }
        tableModel = new CustomerCatalogModel(rows);
    }

    @Override
    public Map<String, JTable> getTables() {
        tables.putAll(this.tableForm.tables);

        JTable table = new JTable(tableModel);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);

                JTable target = (JTable) e.getSource();
                int row = target.getSelectedRow();
                int column = target.getSelectedColumn();
                if (column == 0 && articleDAO.isProduct((String) table.getValueAt(row, column))) {
                    frame.showProductPanel((String) table.getValueAt(row, column), pointOfSale);
                }
            }
        });

        table.setRowHeight(80);
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for(int i = 0; i < tableModel.getColumnCount(); i++) {
            if (i == 2 || i == 5) continue;
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        tables.put("CustomerCatalogTable", table);

        return tables;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        JLabel infoLabel = new JLabel("<html><h3><b>Select the product you would like to buy!</b></h3></html>");
        labels.put("InfoLabel", infoLabel);

        return labels;
    }

    @Override
    public Map<String, JTextField> getFields() {
        fields.putAll(this.tableForm.fields);

        return fields;
    }

    @Override
    public Map<String, JButton> getButtons() {
        buttons.putAll(this.tableForm.getButtons());

        JButton addToTheCartButton = new JButton("Add to the Cart");
        addToTheCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuffer message = new StringBuffer();
                Map<Integer, Integer> selectedRows = tableModel.getSelectedProduct();
                if (!selectedRows.isEmpty()) {
                    selectedRows.forEach((idProduct,quantity) -> {
                        int availability = quantity;
                        IArticleDAO articleDAO = ArticleDAO.getInstance();
                        IArticle product = articleDAO.findById(idProduct);
                        if (!articleDAO.isService(product.getName())) {
                            availability = inventoryDAO.findInventoryByIdProductAndIdPointOfSale(product.getIdArticle(), pointOfSale.getId()).getQuantity();
                        }
                        if (quantity <= availability && quantity > 0) {
                            CartEntry cartEntry = new CartEntry(product, quantity);
                            ShoppingCart.getInstance().addArticle(cartEntry);
                            ShoppingCart.getInstance().setPointOfSale(pointOfSale);
                            message.append(product.getName() + " ,Quantity: " + quantity + " ,Price: "+ product.getPrice() * quantity +" ; Added\n");
                        } else {
                            message.append(product.getName() + " not added because quantity selected is greater then the availability!\n");
                        }
                    });
                    JOptionPane.showMessageDialog(null, message);
                    return;
                }
                JOptionPane.showMessageDialog(null, "Please select something!");
            }
        });

        buttons.put("AddToTheCartButton", addToTheCartButton);

        return buttons;
    }
}
