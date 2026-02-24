package View.Panel;

import DAO.ArticleDAO;
import DAO.IArticleDAO;
import Model.Articles.Article.IArticle;
import Model.Articles.Product.IProduct;
import Model.Articles.Service.Service;
import View.ModifyArticleDecorator.ModifyArticleForm;
import View.ModifyArticleDecorator.ModifyProductFormDecorator;
import View.ModifyArticleDecorator.ModifyServiceFormDecorator;

import javax.swing.*;
import java.awt.*;

public class ModifyArticlePanel extends JPanel {

    IProduct product;
    Service service;
    private JComboBox categoryBox;

    public ModifyArticlePanel(MainFrame frame, ModifyArticleForm modifyArticleForm, String articleName) {

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        IArticle article = articleDAO.findByName(articleName);
        if (articleDAO.isProduct(article.getName())) {
            product = articleDAO.findProductById(article.getIdArticle());
        } else if (articleDAO.isService(articleName)){
            service = articleDAO.findServiceById(article.getIdArticle());
        }

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 500, 500);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel("<html><h3><b>Fill in the field in order to complete the change!</b></h3></html>");

        JLabel nameLabel = modifyArticleForm.getLabels().get("NameLabel");
        JTextField nameField = modifyArticleForm.getFields().get("NameField");
        nameField.setText(article.getName());

        JLabel priceLabel = modifyArticleForm.getLabels().get("PriceLabel");
        JTextField priceField = modifyArticleForm.getFields().get("PriceField");
        priceField.setText(String.valueOf(article.getPrice()));

        JLabel descriptionLabel = modifyArticleForm.getLabels().get("DescriptionLabel");
        JTextArea descriptionArea = modifyArticleForm.getAreas().get("DescriptionArea");
        descriptionArea.setText(article.getDescription());

        JLabel categoryLabel = modifyArticleForm.getLabels().get("CategoryLabel");
        if (modifyArticleForm instanceof ModifyProductFormDecorator) {
            categoryBox = modifyArticleForm.getComboBoxes().get("CategoryProductBox");
        } else if (modifyArticleForm instanceof ModifyServiceFormDecorator) {
            categoryBox = modifyArticleForm.getComboBoxes().get("CategoryServiceBox");
        }
        categoryBox.setSelectedItem(article.getCategory());

        JLabel supplierLabel = modifyArticleForm.getLabels().get("SupplierLabel");
        JComboBox supplierBox = modifyArticleForm.getComboBoxes().get("SupplierBox");
        supplierBox.setSelectedItem(article.getSupplier());

        JButton selectFileButton = modifyArticleForm.getButtons().get("SelectFileButton");
        JButton modifyProductButton = modifyArticleForm.getButtons().get("ModifyProductButton");
        JLabel pathnameLabel = modifyArticleForm.getLabels().get("PathnameLabel");

        JButton modifyServiceButton = modifyArticleForm.getButtons().get("ModifyServiceButton");

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(infoLabel, gbc);
        //
        gbc.gridwidth = 1;
        //
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(nameLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(nameField, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(priceLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(priceField, gbc);
        //
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(descriptionLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(descriptionArea, gbc);
        //
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(categoryLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(categoryBox, gbc);
        //
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(supplierLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(supplierBox, gbc);

        if (modifyArticleForm instanceof ModifyProductFormDecorator) {
            gbc.gridy = 0;
            gbc.gridx = 0;
            gbc.insets = new Insets(5, 0, 0, 5);
            gbc.anchor = GridBagConstraints.LINE_END;
            buttonFormPanel.add(selectFileButton, gbc);

            gbc.gridx = 1;
            gbc.insets = new Insets(5, 0, 0, 0);
            gbc.anchor = GridBagConstraints.LINE_START;
            buttonFormPanel.add(modifyProductButton, gbc);

            gbc.gridy = 1;
            gbc.gridx = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.gridwidth = 2;
            buttonFormPanel.add(pathnameLabel, gbc);
        } else if (modifyArticleForm instanceof ModifyServiceFormDecorator) {
            gbc.gridy = 0;
            gbc.gridx = 0;
            buttonFormPanel.add(modifyServiceButton, gbc);
        }
        //
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonFormPanel, gbc);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
