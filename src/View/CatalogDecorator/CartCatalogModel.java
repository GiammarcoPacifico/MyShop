package View.CatalogDecorator;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class CartCatalogModel extends AbstractTableModel {

    private List<CartRow> rows;

    public CartCatalogModel(List<CartRow> rows) {
        this.rows = rows;
    }

    public List<CartRow> getRows() {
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
        CartRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: return row.getIdProduct();
            case 1: return row.getNameProduct() ;
            case 2: return row.getPriceProduct();
            case 3: return row.getQuantity();
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        CartRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: row.setIdProduct(Integer.parseInt(value.toString()));
            case 1: row.setNameProduct(value.toString());
            case 2: row.setPriceProduct(Float.parseFloat(value.toString()));
            case 3: row.setQuantity(Integer.parseInt(value.toString()));
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public String getColumnName(int columnIndex) {
        switch (columnIndex) {
            case 0: return "ID Product";
            case 1: return "Name";
            case 2: return "Price (€)";
            case 3: return "Quantity";
        }
        return null;
    }

    @Override
    public Class getColumnClass(int columnIndex) {
        return Object.class;
    }

    public void removeRow(int rowIndex) {
        fireTableRowsDeleted(rowIndex, rowIndex);
    }

}
