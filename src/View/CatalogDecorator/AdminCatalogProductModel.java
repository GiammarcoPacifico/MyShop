package View.CatalogDecorator;

import Model.Collocation;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AdminCatalogProductModel extends AbstractTableModel {

    private List<CatalogRow> rows;

    public AdminCatalogProductModel(List<CatalogRow> rows) {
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
            return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        CatalogRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: return row.getArticleName() ;
            case 1: return row.getArticlePrice();
            case 2:
                Blob blob = row.getImage();
                InputStream stream = null;
                try {
                    stream = blob.getBinaryStream();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
                try {
                    ImageIcon icon = new ImageIcon((ImageIO.read(stream).getScaledInstance(80, 80, Image.SCALE_SMOOTH)));
                    return icon;
                }  catch (IOException e) {
                    throw new RuntimeException(e);
                }
            case 3: return row.getLane();
            case 4: return row.getShelf();
            case 5: return row.getSelected();
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        CatalogRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: row.setArticleName(value.toString());
            case 1: row.setArticlePrice(Float.parseFloat(value.toString()));
            case 3: row.setLane(value.toString()); break;
            case 4: row.setShelf(Integer.parseInt(value.toString()));
            case 5: row.setSelected(Boolean.parseBoolean(value.toString()));

        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == 3 || columnIndex == 4 || columnIndex == 5;
    }

    @Override
    public String getColumnName(int columnIndex) {
        switch (columnIndex) {
            case 0: return "Name";
            case 1: return "Price (€)";
            case 2: return "Image";
            case 3: return "Lane";
            case 4: return "Shelf";
            case 5: return "Select";
        }
        return null;
    }

    @Override
    public Class getColumnClass(int columnIndex) {
        if (columnIndex == 2) return ImageIcon.class;
        if (columnIndex == 5) return Boolean.class;

        return Object.class;
    }

    public Map<Integer, Collocation> getSelectedProduct() {
        Map<Integer, Collocation> selectedProducts = new HashMap<>();
        for (CatalogRow row: rows) {
            if (row.getSelected() == true) {

                Collocation collocation = new Collocation(row.getLane(), row.getShelf());

                selectedProducts.put(row.getIdArticle(), collocation);
            }
        }
        return  selectedProducts;
    }
}
