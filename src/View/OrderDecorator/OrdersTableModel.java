package View.OrderDecorator;

import Model.Order;

import javax.swing.table.AbstractTableModel;
import java.util.Date;
import java.util.List;

public class OrdersTableModel extends AbstractTableModel {

    private List<OrderRow> rows;

    public OrdersTableModel(List<OrderRow> rows) {
        this.rows = rows;
    }

    public List<OrderRow> getRows() {
        return rows;
    }

    @Override
    public int getRowCount() {
        return rows.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        OrderRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: return row.getIdOrder();
            case 1: return row.getDate() ;
            case 2: return row.getStatus();
            case 3: return row.getTotalPrice();
            case 4: return row.getTotalQuantity();
            case 5: return row.getPointOfSaleName();
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        OrderRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: row.setIdOrder(Integer.parseInt(value.toString()));
            case 1: row.setDate((Date) value);
            case 2: row.setStatus((Order.Status) value);
            case 3: row.setTotalPrice(Float.parseFloat(value.toString()));
            case 4: row.setTotalQuantity(Integer.parseInt(value.toString()));
            case 5: row.setPointOfSaleName(value.toString());
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public String getColumnName(int columnIndex) {
        switch (columnIndex) {
            case 0: return "ID Order";
            case 1: return "Date";
            case 2: return "Status";
            case 3: return "Total Price (€)";
            case 4: return "Number of Elements";
            case 5: return "Point Of Sale";
        }
        return null;
    }

    @Override
    public Class getColumnClass(int columnIndex) {
        return Object.class;
    }
}
