package View.CatalogDecorator;

import Business.Bridge.DocumentOrder;
import Business.Bridge.PdfBoxAPI;
import Business.CartEntry;
import Business.EmailBusiness;
import Business.ShoppingCart;
import DAO.*;
import Model.Articles.Article.IArticle;
import Model.Order;
import Model.PointOfSale.Inventory;
import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;
import View.Panel.MainFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import java.util.List;
import java.util.Map;

public class CartFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    CartCatalogModel tableModel;

    JTable table;

    public CartFormDecorator(TableForm tableForm, MainFrame frame) {
        this.tableForm = tableForm;
        this.frame = frame;

        List<CartRow> rows = new ArrayList<>();

        ArrayList<CartEntry> entries = ShoppingCart.getInstance().getEntries();

        for (CartEntry entry: entries) {
            CartRow row = new CartRow();
            row.setIdProduct(entry.getArticle().getIdArticle());
            row.setNameProduct(entry.getArticle().getName());
            row.setPriceProduct(entry.getArticle().getPrice());
            row.setQuantity(entry.getQuantity());
            rows.add(row);
        }

        tableModel = new CartCatalogModel(rows);

    }

    @Override
    public Map<String, JTable> getTables() {
        tables.putAll(this.tableForm.tables);

        table = new JTable(tableModel);

        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for(int i = 0; i < tableModel.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        tables.put("CartTable", table);

        return tables;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        String pointOfSale;
        if (ShoppingCart.getInstance().getPointOfSale() == null) {
            pointOfSale = "";
        } else {
            pointOfSale = "&lt;" + ShoppingCart.getInstance().getPointOfSale().getName() + "&gt;";
        }

        JLabel infoLabel = new JLabel("<html><h3><b>" + ShoppingCart.getInstance().getCustomer().getUsername() + "'s Cart " + pointOfSale + "</b></h3></html>");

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

        JButton addQuantityButton = new JButton("Add Quantity");
        JButton reduceQuantityButton = new JButton("Reduce Quantity");
        JButton removeEntryButton = new JButton("Remove Article");
        JButton confirmCartButton = new JButton("Confirm Cart");


        addQuantityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                CartCatalogModel tModel = (CartCatalogModel) table.getModel();
                CartRow selectCartRow = tModel.getRows().get(selectedRow);

                IArticleDAO articleDAO = ArticleDAO.getInstance();
                CartEntry cartEntry = ShoppingCart.getInstance().getSpecificEntry(articleDAO.findById(selectCartRow.getIdProduct()));
                cartEntry.addQuantity(1);

                frame.showCart();
            }
        });

        reduceQuantityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int selectedRow = table.getSelectedRow();

                CartCatalogModel tModel = (CartCatalogModel) table.getModel();
                CartRow selectCartRow = tModel.getRows().get(selectedRow);

                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IArticle article = articleDAO.findById(selectCartRow.getIdProduct());
                CartEntry cartEntry = ShoppingCart.getInstance().getSpecificEntry(article);
                cartEntry.subtractQuantity(1);

                if (selectCartRow.getQuantity() <= 1) {
                    tModel.removeRow(selectedRow);
                    ShoppingCart.getInstance().removeArticle(article);
                }

                frame.showCart();
            }
        });

        removeEntryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int selectedRow = table.getSelectedRow();

                CartCatalogModel tModel = (CartCatalogModel) table.getModel();
                CartRow selectCartRow = tModel.getRows().get(selectedRow);

                IArticleDAO articleDAO = ArticleDAO.getInstance();
                IArticle prodotto = articleDAO.findById(selectCartRow.getIdProduct());

                tModel.removeRow(selectedRow);
                ShoppingCart.getInstance().removeArticle(prodotto);

                frame.showCart();
            }
        });

        confirmCartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Customer customer = ShoppingCart.getInstance().getCustomer();

                IArticleDAO articleDAO = ArticleDAO.getInstance();

                IOrderDAO orderDAO = OrderDAO.getInstance();
                orderDAO.addOrder(customer);
                Order order = orderDAO.findLastOrderByCustomer(customer);

                IInventoryDAO inventoryDAO = InventoryDAO.getInstance();
                PointOfSale pointOfSale = ShoppingCart.getInstance().getPointOfSale();

                ArrayList<CartEntry> cartEntries = ShoppingCart.getInstance().getEntries();
                if (!cartEntries.isEmpty()) {
                    IOrderEntryDAO orderEntryDAO = OrderEntryDAO.getInstance();
                    for (CartEntry entry: cartEntries) {
                        orderEntryDAO.attachEntryToOrder(order, entry);
                        if (articleDAO.isProduct(entry.getArticle().getName())) {
                            Inventory inventory = inventoryDAO.findInventoryByIdProductAndIdPointOfSale(entry.getArticle().getIdArticle(), pointOfSale.getId());
                            inventoryDAO.decreaseQuantity(inventory, entry.getQuantity());
                        }
                    }

                    System.out.println("Order added to DB!");
                    DocumentOrder documentOrder = new DocumentOrder(new PdfBoxAPI());
                    documentOrder.makePdf();
                    System.out.println("Pdf created!");

                    EmailBusiness emailBusiness = new EmailBusiness(ShoppingCart.getInstance().getCustomer().getEmail(), "Order", "Thanks for buying from us", ".idea/pdfoutput/order.pdf");
                    emailBusiness.sendEmailAttachment();

                    ShoppingCart.deleteSession();

                    frame.showCart();

                } else {
                    JOptionPane.showMessageDialog(null, "The order is empty!");
                }
            }
        });

        buttons.put("RemoveEntryButton", removeEntryButton);
        buttons.put("ReduceQuantityButton", reduceQuantityButton);
        buttons.put("AddQuantityButton", addQuantityButton);
        buttons.put("ConfirmCartButton", confirmCartButton);

        return buttons;
    }
}
