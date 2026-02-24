package View.CatalogDecorator;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class CompositeCatalogModel extends AbstractTableModel {

    private List<CatalogRow> rows;

    public CompositeCatalogModel(List<CatalogRow> rows) {
        this.rows = rows;
    }

    public List<CatalogRow> getRows() {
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
        CatalogRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: return row.getIdArticle();
            case 1: return row.getArticleName() ;
            case 2: return row.getArticlePrice();
            case 3: return row.getSelected();
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        CatalogRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: row.setIdArticle(Integer.parseInt(value.toString()));
            case 1: row.setArticleName(value.toString());
            case 2: row.setArticlePrice(Float.parseFloat(value.toString()));
            case 3: row.setSelected(Boolean.parseBoolean(value.toString()));
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == 3;
    }

    @Override
    public String getColumnName(int columnIndex) {
        switch (columnIndex) {
            case 0: return "ID Product";
            case 1: return "Name";
            case 2: return "Price (€)";
            case 3: return "Select";
        }
        return null;
    }

    @Override
    public Class getColumnClass(int columnIndex) {
        if (columnIndex == 3) return Boolean.class;

        return Object.class;
    }

    public ArrayList<Integer> getSelectedArticle() {
        ArrayList<Integer> selectedId = new ArrayList<>();
        for (CatalogRow row: rows) {
            if (row.getSelected() == true) {
                selectedId.add(row.getIdArticle());
            }
        }
        return selectedId;
    }
}
