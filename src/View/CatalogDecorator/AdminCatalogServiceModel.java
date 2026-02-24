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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class AdminCatalogServiceModel extends AbstractTableModel {

    private List<CatalogRow> rows;

    public AdminCatalogServiceModel(List<CatalogRow> rows) {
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
        CatalogRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: return row.getArticleName() ;
            case 1: return row.getArticlePrice();
            case 2: return row.getSelected();
        }
        return null;
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        CatalogRow row = rows.get(rowIndex);
        switch (columnIndex) {
            case 0: row.setArticleName(value.toString());
            case 1: row.setArticlePrice(Float.parseFloat(value.toString()));
            case 2: row.setSelected(Boolean.parseBoolean(value.toString()));

        }
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == 2;
    }

    @Override
    public String getColumnName(int columnIndex) {
        switch (columnIndex) {
            case 0: return "Name";
            case 1: return "Price (€)";
            case 2: return "Select";
        }
        return null;
    }

    @Override
    public Class getColumnClass(int columnIndex) {
        if (columnIndex == 2) return Boolean.class;

        return Object.class;
    }

    public ArrayList<Integer> getSelectedService() {
        ArrayList<Integer> selectedServices = new ArrayList<>();
        for (CatalogRow row: rows) {
            if (row.getSelected() == true) {

                selectedServices.add(row.getIdArticle());
            }
        }
        return  selectedServices;
    }


}
