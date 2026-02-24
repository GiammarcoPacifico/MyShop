package View.CatalogDecorator;

import DAO.ArticleDAO;
import DAO.IArticleDAO;
import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import View.InsertArticleDecorator.CustomInsertArticleFormDecorator;
import View.InsertArticleDecorator.InsertArticleForm;
import View.Panel.MainFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CompositeTableFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    CompositeCatalogModel tableModel;

    public CompositeTableFormDecorator(TableForm tableForm, MainFrame frame) {
        this.tableForm = tableForm;
        this.frame = frame;

        List<CatalogRow> rows = new ArrayList<>();

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        ArrayList<IProduct> products = articleDAO.findAllProducts();

        for (IArticle article: products) {
            CatalogRow row = new CatalogRow();
            row.setIdArticle(article.getIdArticle());
            row.setArticleName(article.getName());
            row.setArticlePrice(article.getPrice());
            rows.add(row);
        }
        tableModel = new CompositeCatalogModel(rows);
    }

    @Override
    public Map<String, JTable> getTables() {
        tables.putAll(this.tableForm.tables);

        JTable table = new JTable(tableModel);

        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for(int i = 0; i < tableModel.getColumnCount(); i++) {
            if (i == 3) continue;
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        tables.put("InsertCompositeTable", table);

        return tables;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        JLabel infoLabel = new JLabel("<html><h3><b>Select the product you would like to merge!</b></h3></html>");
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

        JButton addSelectedButton = new JButton("Add Selected");

        addSelectedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ArrayList<Integer> selectedProducts = tableModel.getSelectedArticle();
                for (int i = 0; i < selectedProducts.size(); i++) {
                    System.out.println("ID Product Selected: " + selectedProducts.get(i));
                }
                frame.showInsertComposite(selectedProducts);
                JOptionPane.showMessageDialog(null,"Products selected");
            }
        });

        buttons.put("SelectProducts", addSelectedButton);

        return buttons;
    }
    
}
