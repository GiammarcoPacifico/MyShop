package View.CatalogDecorator;


import DAO.*;
import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import Model.Collocation;
import Model.PointOfSale.Inventory;
import Model.PointOfSale.PointOfSale;
import View.Panel.MainFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AdminServiceTableFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    AdminCatalogServiceModel tableModel;

    PointOfSale pointOfSale;

    public AdminServiceTableFormDecorator(TableForm tableForm, MainFrame frame, String pointOfSaleName) {
        this.tableForm = tableForm;
        this.frame = frame;

        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        pointOfSale = pointOfSaleDAO.findByName(pointOfSaleName);

        List<CatalogRow> rows = new ArrayList<>();

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        ArrayList<IArticle> services = articleDAO.findAllServicesNotProvidedByAPointOfSale(pointOfSale.getId());

        for (IArticle service: services) {
            CatalogRow row = new CatalogRow();
            row.setIdArticle(service.getIdArticle());
            row.setArticleName(service.getName());
            row.setArticlePrice(service.getPrice());
            rows.add(row);
        }
        tableModel = new AdminCatalogServiceModel(rows);
    }

    @Override
    public Map<String, JTable> getTables() {
        tables.putAll(this.tableForm.tables);

        JTable table = new JTable(tableModel);

        table.setRowHeight(80);
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for(int i = 0; i < tableModel.getColumnCount(); i++) {
            if (i == 2) continue;
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        tables.put("AdminServiceCatalogTable", table);

        return tables;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        JLabel infoLabel = new JLabel("<html><h3><b>Select the services you would like to provide!</b></h3></html>");
        labels.put("InfoLabel", infoLabel);

        return labels;
    }

    @Override
    public Map<String, JTextField> getFields() {
        fields.putAll(this.tableForm.fields);

        return fields;
    }


    @Override
    public Map<String, JButton> getButtons() {
        buttons.putAll(this.tableForm.getButtons());

        JButton addtoProvide = new JButton("Add to the Catalog");
        addtoProvide.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                StringBuffer message = new StringBuffer();
                ArrayList<Integer> selectedRows = tableModel.getSelectedService();
                if (!selectedRows.isEmpty()) {
                    selectedRows.forEach((idService) -> {

                        IArticleDAO articleDAO = ArticleDAO.getInstance();
                        IArticle service = articleDAO.findServiceById(idService);

                        PointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
                        if (pointOfSaleDAO.addService(pointOfSale, service) == 1) {
                            message.append(service.getName() + " ,Price: "+ service.getPrice() + "; Added\n");
                        } else {
                            message.append("Service not Added");
                        }
                    });
                    JOptionPane.showMessageDialog(null, message);
                    frame.showInsertCatalog(pointOfSale.getName(), "Service");
                    return;
                }
                JOptionPane.showMessageDialog(null, "Please select something!");

            }
        });

        buttons.put("AddToProvide", addtoProvide);

        return buttons;
    }
}
