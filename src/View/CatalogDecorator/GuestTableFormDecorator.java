package View.CatalogDecorator;

import DAO.ArticleDAO;
import DAO.IArticleDAO;
import DAO.IPointOfSaleDAO;
import DAO.PointOfSaleDAO;
import Model.Articles.Product.IProduct;
import Model.PointOfSale.PointOfSale;
import View.Panel.MainFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GuestTableFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    GuestCatalogModel tableModel;

    PointOfSale pointOfSale;

    public GuestTableFormDecorator(TableForm tableForm, MainFrame frame, String pointOfSaleName) {
        this.tableForm = tableForm;
        this.frame = frame;

        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        pointOfSale = pointOfSaleDAO.findByName(pointOfSaleName);

        List<CatalogRow> rows = new ArrayList<>();

        IArticleDAO prodottoDAO = ArticleDAO.getInstance();
        ArrayList<IProduct> products = prodottoDAO.findAllProductsInInventory(pointOfSale.getId());

        for (IProduct prodotto: products) {
            CatalogRow row = new CatalogRow();
            row.setIdArticle(prodotto.getIdArticle());
            row.setArticleName(prodotto.getName());
            row.setArticlePrice(prodotto.getPrice());
            row.setImage(prodotto.getImage());
            rows.add(row);
        }
        tableModel = new GuestCatalogModel(rows);
    }

    @Override
    public Map<String, JTable> getTables() {
        tables.putAll(this.tableForm.tables);

        JTable table = new JTable(tableModel);

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);

                JTable target = (JTable) e.getSource();
                int row = target.getSelectedRow();
                int column = target.getSelectedColumn();
                System.out.println("OK " + row + " " + column);
                if (column == 0) {
                    System.out.println("premuto " + row);
                    frame.showProductPanel((String) table.getValueAt(row, column), pointOfSale);
                }
            }
        });

        table.setRowHeight(80);
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for(int i = 0; i < tableModel.getColumnCount(); i++) {
            if (i == 2) continue;
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        tables.put("GuestCatalogTable", table);

        return tables;
    }

    @Override
    public Map<String, JTextField> getFields() {
        fields.putAll(this.tableForm.fields);

        return fields;
    }


    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        return labels;
    }

    @Override
    public Map<String, JButton> getButtons() {
        buttons.putAll(this.tableForm.getButtons());

        return buttons;
    }
}
