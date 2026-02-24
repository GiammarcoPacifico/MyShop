package View.OrderDecorator;


import javax.swing.table.AbstractTableModel;
import java.util.List;

public class OrderEntriesTableModel extends AbstractTableModel {

    private List<OrderEntryRow> rows;

    public OrderEntriesTableModel(List<OrderEntryRow> rows) {
        this.rows = rows;
    }

    public List<OrderEntryRow> getRows() {
        return rows;
    }

    @Override
    public int getRowCount() {
        return rows.size();
    }

    @Override
    public int getColumnCount() {
        return 4;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        OrderEntryRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: return row.getArticleName();
            case 1: return row.getArticlePrice() ;
            case 2: return row.getQuantity();
            case 3: return row.getTotalPrice();
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        OrderEntryRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: row.setArticleName(value.toString());
            case 1: row.setArticlePrice(Float.parseFloat(value.toString()));
            case 2: row.setQuantity(Integer.parseInt(value.toString()));
            case 3: row.setTotalPrice(Float.parseFloat(value.toString()));
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public String getColumnName(int columnIndex) {
        switch (columnIndex) {
            case 0: return "Article Name";
            case 1: return "Price (€)";
            case 2: return "Quantity";
            case 3: return "Total Price (€)";
        }
        return null;
    }

    @Override
    public Class getColumnClass(int columnIndex) {
        return Object.class;
    }
}
