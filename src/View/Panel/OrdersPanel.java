package View.Panel;

import Business.SessionManager;
import DAO.IOrderDAO;
import DAO.IOrderEntryDAO;
import DAO.OrderDAO;
import DAO.OrderEntryDAO;
import Model.Order;
import Model.OrderEntry;
import Model.Users.Customer;
import View.OrderDecorator.OrderRow;
import View.OrderDecorator.OrdersTableModel;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class OrdersPanel extends JPanel {

    public OrdersPanel(MainFrame frame) {

        Customer customer = (Customer) SessionManager.getSession().get(SessionManager.LOGGED_USER);

        IOrderDAO orderDAO = OrderDAO.getInstance();
        ArrayList<Order> orders = orderDAO.findAllByCustomer(customer);
        IOrderEntryDAO orderEntryDAO = OrderEntryDAO.getInstance();

        DecimalFormat df = new DecimalFormat();
        df.setMaximumFractionDigits(2);

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 800, 600);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JLabel infoLabel = new JLabel("<html><h3><b>" + customer.getUsername() + "'s orders</b></h3></html>");

        List<OrderRow> rows = new ArrayList<>();

        for (Order order: orders) {
            OrderRow row = new OrderRow();

            ArrayList<OrderEntry> entries = orderEntryDAO.findAllByIdOrder(order.getIdOrder());

            int totalQuantity = 0;
            float totalPrice = 0f;

            for (OrderEntry entry: entries) {
                totalQuantity += entry.getQuantity();
                totalPrice += (entry.getQuantity() * entry.getArticle().getPrice());
            }

            BigDecimal bd = new BigDecimal(totalPrice).setScale(2, RoundingMode.HALF_UP);
            totalPrice = (float) bd.doubleValue();

            row.setIdOrder(order.getIdOrder());
            row.setDate(order.getDate());
            row.setStatus(order.getState());
            row.setTotalPrice(totalPrice);
            row.setTotalQuantity(totalQuantity);
            row.setPointOfSaleName(order.getPointOfSale().getName());
            rows.add(row);

        }

        OrdersTableModel tableModel = new OrdersTableModel(rows);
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
        JButton showEntriesButton = new JButton("Show Entries");
        showEntriesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                OrdersTableModel tModel = (OrdersTableModel) table.getModel();
                OrderRow selectedOrderRow = tModel.getRows().get(selectedRow);

                frame.showOrderEntries(selectedOrderRow.getIdOrder());
            }
        });

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(showEntriesButton, gbc);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
