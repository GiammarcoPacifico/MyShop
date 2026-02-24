package View.ModifyArticleDecorator;

import View.Listener.ModifyProductListener;
import View.Listener.ModifyServiceListener;
import View.Panel.MainFrame;

import javax.swing.*;

public class ModifyArticleFormDecorator extends ModifyArticleForm {

    private MainFrame frame;

    private String articleName;

    public ModifyArticleFormDecorator(MainFrame frame, String articleName) {
        this.frame = frame;
        this.articleName = articleName;

        JLabel infoLabel = new JLabel("<html><h4><b>Fill in the field in order to change the article!</b></h4></html>");
        JLabel nameLabel = new JLabel("Name: ");
        JLabel priceLabel = new JLabel("Price: ");
        JLabel descriptionLabel = new JLabel("Description: ");
        JLabel categoryLabel = new JLabel("Category: ");
        JLabel supplierLabel = new JLabel("Supplier: ");
        JLabel pathnameLabel = new JLabel();

        labels.put("InfoLabel", infoLabel);
        labels.put("NameLabel", nameLabel);
        labels.put("PriceLabel", priceLabel);
        labels.put("DescriptionLabel", descriptionLabel);
        labels.put("CategoryLabel",categoryLabel);
        labels.put("SupplierLabel", supplierLabel);
        labels.put("PathnameLabel", pathnameLabel);

        JTextField nameField = new JTextField(15);
        JTextField priceField = new JTextField(7);

        fields.put("NameField", nameField);
        fields.put("PriceField", priceField);

        JTextArea descriptionArea = new JTextArea(9,30);
        areas.put("DescriptionArea", descriptionArea);

        JComboBox supplierBox = new JComboBox();

        JComboBox categoryProductBox = new JComboBox();

        JComboBox categoryServiceBox = new JComboBox();

        comboBoxes.put("SupplierBox", supplierBox);

        comboBoxes.put("CategoryProductBox", categoryProductBox);

        comboBoxes.put("CategoryServiceBox", categoryServiceBox);

        JButton modifyServiceButton = new JButton("Modify Service");
        buttons.put("ModifyServiceButton", modifyServiceButton);

        JButton selectFileButton = new JButton("Select File");
        buttons.put("SelectFileButton", selectFileButton);

        JButton modifyProductButton = new JButton("Modify Product");
        buttons.put("ModifyProductButton", modifyProductButton);

        ModifyServiceListener modifyServiceListener = new ModifyServiceListener(frame, nameField, priceField, descriptionArea, categoryServiceBox, supplierBox, articleName);

        modifyServiceButton.setActionCommand(ModifyServiceListener.MODIFYSERVICE_BTN);
        modifyServiceButton.addActionListener(modifyServiceListener);

        ModifyProductListener modifyProductListener = new ModifyProductListener(frame, nameField, priceField, descriptionArea, categoryProductBox, supplierBox, pathnameLabel, articleName);

        selectFileButton.setActionCommand(ModifyProductListener.SELECTFILE_BTN);
        selectFileButton.addActionListener(modifyProductListener);

        modifyProductButton.setActionCommand(ModifyProductListener.MODIFYPRODUCT_BTN);
        modifyProductButton.addActionListener(modifyProductListener);

    }

}
