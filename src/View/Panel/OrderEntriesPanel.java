package View.Panel;

import Business.CartEntry;
import Business.ShoppingCart;
import DAO.IOrderDAO;
import DAO.IOrderEntryDAO;
import DAO.OrderDAO;
import DAO.OrderEntryDAO;
import Model.Order;
import Model.OrderEntry;
import View.OrderDecorator.OrderEntriesTableModel;
import View.OrderDecorator.OrderEntryRow;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class OrderEntriesPanel extends JPanel {

    public OrderEntriesPanel(MainFrame frame, int idOrder) {

        IOrderDAO orderDAO = OrderDAO.getInstance();
        Order order = orderDAO.findById(idOrder);

        IOrderEntryDAO orderEntryDAO = OrderEntryDAO.getInstance();
        ArrayList<OrderEntry> entries = orderEntryDAO.findAllByIdOrder(idOrder);

        List<OrderEntryRow> rows = new ArrayList<>();

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 600, 600);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel("<html><h3><b>" + idOrder + "# Order's Entries</b></h3></html>");

        for (OrderEntry entry: entries) {
            OrderEntryRow row = new OrderEntryRow();

            float totalPrice = entry.getArticle().getPrice() * entry.getQuantity();

            BigDecimal bd = new BigDecimal(totalPrice).setScale(2, RoundingMode.HALF_UP);
            totalPrice = (float) bd.doubleValue();

            row.setArticleName(entry.getArticle().getName());
            row.setArticlePrice(entry.getArticle().getPrice());
            row.setQuantity(entry.getQuantity());
            row.setTotalPrice(totalPrice);
            rows.add(row);

        }
        OrderEntriesTableModel tableModel = new OrderEntriesTableModel(rows);
        JTable table = new JTable(tableModel);

        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tableModel.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(infoLabel, gbc);
        //
        gbc.gridwidth = 1;
        //
        gbc.gridy = 1;
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        formPanel.add(scrollPane, gbc);
        //
        JButton retrieveOrderButton = new JButton("Retrive Order");
        retrieveOrderButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ShoppingCart.deleteSession();
                for (OrderEntry entry: entries) {
                    CartEntry cartEntry = new CartEntry(entry.getArticle(), entry.getQuantity());
                    ShoppingCart.getInstance().addArticle(cartEntry);
                }
                JOptionPane.showMessageDialog(null, "Cart Retrivied");
                ShoppingCart.getInstance().setPointOfSale(order.getPointOfSale());
                frame.showCart();
            }
        });

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(retrieveOrderButton, gbc);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}

