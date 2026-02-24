package View.CatalogDecorator;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ManagerCatalogModel extends AbstractTableModel {

    private List<InventoryRow> rows;

    public ManagerCatalogModel(List<InventoryRow> rows) {
        this.rows = rows;
    }

    public List<InventoryRow> getRows() {
        return rows;
    }

    @Override
    public int getRowCount() {
        return rows.size();
    }

    @Override
    public int getColumnCount() {
        return 7;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        InventoryRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: return row.getIdProduct();
            case 1: return row.getNameProduct() ;
            case 2: return row.getPriceProduct();
            case 3: return row.getQuantity();
            case 4: return row.getLane();
            case 5: return row.getShelf();
            case 6: return row.getType();
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        InventoryRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: row.setIdProduct(Integer.parseInt(value.toString()));
            case 1: row.setNameProduct(value.toString());
            case 2: row.setPriceProduct(Float.parseFloat(value.toString()));
            case 3: row.setQuantity(Integer.parseInt(value.toString()));
            case 4: row.setLane(value.toString());
            case 5: row.setShelf(value.toString());
            case 6: row.setType(value.toString());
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
            case 4: return "Lane";
            case 5: return "Shelf";
            case 6: return "Type";
        }
        return null;
    }

    @Override
    public Class getColumnClass(int columnIndex) {
        return Object.class;
    }

}
