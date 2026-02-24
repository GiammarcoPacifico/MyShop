package View.CatalogDecorator;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.List;


public class GuestCatalogModel extends AbstractTableModel {

    private List<CatalogRow> rows;

    public GuestCatalogModel(List<CatalogRow> rows) {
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
            return 3;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        CatalogRow riga = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: return riga.getArticleName() ;
            case 1: return riga.getArticlePrice();
            case 2:
                Blob blob = riga.getImage();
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
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        CatalogRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: row.setArticleName(value.toString());
            case 1: row.setArticlePrice(Float.parseFloat(value.toString()));
        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false;
    }

    @Override
    public String getColumnName(int columnIndex) {
        switch (columnIndex) {
            case 0: return "Name";
            case 1: return "Price (€)";
            case 2: return "Image";
        }
        return null;
    }

    @Override
    public Class getColumnClass(int columnIndex) {
        if (columnIndex == 2) return ImageIcon.class;

        return Object.class;
    }

}
