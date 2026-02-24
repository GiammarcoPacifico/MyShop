package View.Panel;

import View.InsertArticleDecorator.InsertArticleForm;
import View.InsertArticleDecorator.InsertProductFormDecorator;
import View.InsertArticleDecorator.InsertServiceFormDecorator;

import javax.swing.*;
import java.awt.*;

public class InsertArticlePanel extends JPanel {

    private JComboBox categoryBox;

    public InsertArticlePanel(MainFrame frame, InsertArticleForm insertArticleForm) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 500, 450);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel("<html><h3><b>Fill in the field in order insert a new Article!</b></h3></html>");

        JLabel nameLabel = insertArticleForm.getLabels().get("NameLabel");
        JTextField nameField = insertArticleForm.getFields().get("NameField");

        JLabel priceLabel = insertArticleForm.getLabels().get("PriceLabel");
        JTextField priceField = insertArticleForm.getFields().get("PriceField");

        JLabel descriptionLabel = insertArticleForm.getLabels().get("DescriptionLabel");
        JTextArea descriptionArea = insertArticleForm.getAreas().get("DescriptionArea");

        JLabel categoryLabel = insertArticleForm.getLabels().get("CategoryLabel");
        if (insertArticleForm instanceof InsertProductFormDecorator) {
            categoryBox = insertArticleForm.getComboBoxes().get("CategoryProductBox");
        } else if (insertArticleForm instanceof InsertServiceFormDecorator) {
            categoryBox = insertArticleForm.getComboBoxes().get("CategoryServiceBox");
        }

        JLabel supplierLabel = insertArticleForm.getLabels().get("SupplierLabel");
        JComboBox supplierBox = insertArticleForm.getComboBoxes().get("SupplierBox");

        JButton selectFileButton = insertArticleForm.getButtons().get("SelectFileProductButton");
        JButton insertProductButton = insertArticleForm.getButtons().get("InsertProductButton");
        JLabel pathnameLabel = insertArticleForm.getLabels().get("PathnameLabel");

        JButton insertServiceButton = insertArticleForm.getButtons().get("InsertServiceButton");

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


        if (insertArticleForm instanceof InsertProductFormDecorator) {
            gbc.gridy = 0;
            gbc.gridx = 0;
            gbc.insets = new Insets(5, 0, 0, 5);
            gbc.anchor = GridBagConstraints.LINE_END;
            buttonFormPanel.add(selectFileButton, gbc);

            gbc.gridx = 1;
            gbc.insets = new Insets(5, 0, 0, 0);
            gbc.anchor = GridBagConstraints.LINE_START;
            buttonFormPanel.add(insertProductButton, gbc);
            //
            gbc.gridy = 2;
            gbc.gridx = 0;
            gbc.gridwidth = 2;
            buttonFormPanel.add(pathnameLabel, gbc);
        } else if (insertArticleForm instanceof InsertServiceFormDecorator) {
            gbc.gridy = 0;
            gbc.gridx = 0;
            buttonFormPanel.add(insertServiceButton, gbc);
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

