package View.CatalogDecorator;


import DAO.ArticleDAO;
import DAO.IArticleDAO;
import Model.Articles.Article.IArticle;
import View.Panel.MainFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ModifyArticleTableFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    ModifyArticleCatalogModel tableModel;


    public ModifyArticleTableFormDecorator(TableForm tableForm, MainFrame frame) {
        this.tableForm = tableForm;
        this.frame = frame;

        List<CatalogRow> rows = new ArrayList<>();

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        ArrayList<IArticle> articles = articleDAO.findAll();

        for (IArticle article: articles) {
            CatalogRow row = new CatalogRow();
            row.setIdArticle(article.getIdArticle());
            row.setArticleName(article.getName());
            row.setArticlePrice(article.getPrice());
            rows.add(row);
        }
        tableModel = new ModifyArticleCatalogModel(rows);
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
                if (column == 1) {
                    System.out.println("Pressed " + row);
                    String articleName = (String) table.getValueAt(row, column);
                    IArticleDAO articleDAO = ArticleDAO.getInstance();
                    IArticle article = articleDAO.findByName(articleName);
                    if (articleDAO.isProduct(article.getName())) {
                        frame.showModifyProduct(article.getName());
                    } else if (articleDAO.isService(articleName)){
                        frame.showModifyService(article.getName());
                    }
                }
            }
        });

        table.setRowHeight(80);
        table.getTableHeader().setResizingAllowed(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for(int i = 0; i < tableModel.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        tables.put("ModifyArticleTable", table);

        return tables;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        JLabel infoLabel = new JLabel("<html><h3><b>Select the article you would like to modify!</b></h3></html>");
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


        return buttons;
    }


}
