package View.CatalogDecorator;

import Business.RemoveArticleBusiness;
import DAO.ArticleDAO;
import DAO.IArticleDAO;
import Model.Articles.Article.IArticle;
import View.Panel.MainFrame;


import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RemoveArticleTableFormDecorator extends CustomTableFormDecorator {

    private MainFrame frame;

    RemoveArticleCatalogModel tableModel;

    public RemoveArticleTableFormDecorator(TableForm tableForm, MainFrame frame) {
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
        tableModel = new RemoveArticleCatalogModel(rows);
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

        tables.put("RemoveArticleTable", table);

        return tables;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.tableForm.labels);

        JLabel infoLabel = new JLabel("<html><h3><b>Select the article you would like to remove!</b></h3></html>");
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

        JButton removeSelectedButton = new JButton("Remove Selected");

        removeSelectedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ArrayList<Integer> selectedArticles = tableModel.getSelectedArticle();

                for (int i = 0; i < selectedArticles.size(); i++) {
                    System.out.println("ID Article Selected: " + selectedArticles.get(i));
                    RemoveArticleBusiness removeArticleBusiness = new RemoveArticleBusiness(selectedArticles.get(i));
                    removeArticleBusiness.execute();

                    frame.showRemoveArticles();
                }
                JOptionPane.showMessageDialog(null,"Article/es removed");
            }
        });

        buttons.put("RemoveSelectedButton", removeSelectedButton);

        return buttons;
    }

}
