package View.InsertArticleDecorator;


import View.Listener.InsertCompositeListener;
import View.Listener.InsertProductListener;
import View.Listener.InsertServiceListener;
import View.Panel.MainFrame;
import javax.swing.*;
import java.util.ArrayList;


public class InsertArticleFormDecorator extends InsertArticleForm {

    private MainFrame frame;

    public InsertArticleFormDecorator(MainFrame frame) {
        this.frame = frame;

        JLabel infoLabel = new JLabel("<html><h4><b>Fill in the field in order to complete the registration!</b></h4></html>");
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

        JButton insertServiceButton = new JButton("Insert Service");
        buttons.put("InsertServiceButton", insertServiceButton);

        JButton selectFileProductButton = new JButton("Select File");
        buttons.put("SelectFileProductButton", selectFileProductButton);

        JButton selectFileCompositeButton = new JButton("Select File");
        buttons.put("SelectFileCompositeButton", selectFileCompositeButton);

        JButton insertProductButton = new JButton("Insert Product");
        buttons.put("InsertProductButton", insertProductButton);

        JButton insertCompositeButton = new JButton("Insert Products");
        buttons.put("InsertCompositeButton", insertCompositeButton);

        ArrayList<Integer> idComponents = new ArrayList<>();
        arrayLists.put("IdComponentsList", idComponents);

        InsertServiceListener serviceListener = new InsertServiceListener(frame, nameField, priceField, descriptionArea, categoryServiceBox, supplierBox);

        insertServiceButton.setActionCommand(InsertServiceListener.INSERTSERVICE_BTN);
        insertServiceButton.addActionListener(serviceListener);

        InsertProductListener insertProductListener = new InsertProductListener(frame, nameField, priceField, descriptionArea, categoryProductBox, supplierBox, pathnameLabel);

        insertProductButton.setActionCommand(InsertProductListener.INSERTPRODUCT_BTN);
        insertProductButton.addActionListener(insertProductListener);

        selectFileProductButton.setActionCommand(InsertProductListener.SELECTFILE_BTN);
        selectFileProductButton.addActionListener(insertProductListener);

        InsertCompositeListener insertCompositeListener = new InsertCompositeListener(frame, nameField, priceField, descriptionArea, categoryProductBox, supplierBox, pathnameLabel, idComponents);

        insertCompositeButton.setActionCommand(InsertCompositeListener.INSERTCOMPOSITE_BTN);
        insertCompositeButton.addActionListener(insertCompositeListener);

        selectFileCompositeButton.setActionCommand(InsertCompositeListener.SELECTFILE_BTN);
        selectFileCompositeButton.addActionListener(insertCompositeListener);


    }

}
