package View.HomeDecorator;


import View.Listener.CustomMenuListener;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class AdminMenuDecorator extends CustomMenuDecorator {

    private MainFrame frame;

    private CustomMenuListener customMenuListener;

    public AdminMenuDecorator(Menu menu, MainFrame frame) {
        this.menu = menu;
        this.frame = frame;
        customMenuListener = new CustomMenuListener(frame);

    }


    @Override
    public List<JButton> getButtons() {

        buttons.addAll(this.menu.getButtons());

        //funzioni dell'admin
        JButton insertPointOfSaleButton = new JButton("Insert Point of Sale");
        JButton insertProductButton = new JButton("Insert Product");
        JButton insertServiceButton = new JButton("Insert Service");
        JButton insertCompositeButton = new JButton("Insert Composite");
        JButton modifyArticleButton = new JButton("Modify Article");
        JButton removeArticleButton = new JButton("Remove Article");
        JButton insertCategoryButton = new JButton("Insert Category");
        JButton insertSupplierButton = new JButton("Insert Supplier");
        JButton insertManagerButton = new JButton("Insert Manager");
        JButton createCatalogButton = new JButton("Create Catalog");

        //action command, listener...
        insertPointOfSaleButton.setActionCommand(CustomMenuListener.INSERTPOINTOFSALE_BTN);
        insertPointOfSaleButton.addActionListener(customMenuListener);

        insertProductButton.setActionCommand(CustomMenuListener.INSERTPRODUCT_BTN);
        insertProductButton.addActionListener(customMenuListener);

        modifyArticleButton.setActionCommand(CustomMenuListener.MODIFYCATALOGARTICLE_BTN);
        modifyArticleButton.addActionListener(customMenuListener);

        removeArticleButton.setActionCommand(CustomMenuListener.DELETEPRODUCT_BTN);
        removeArticleButton.addActionListener(customMenuListener);

        insertCategoryButton.setActionCommand(CustomMenuListener.INSERTCATEGORY_BTN);
        insertCategoryButton.addActionListener(customMenuListener);

        insertSupplierButton.setActionCommand(CustomMenuListener.INSERTSUPPLIER_BTN);
        insertSupplierButton.addActionListener(customMenuListener);

        insertServiceButton.setActionCommand(CustomMenuListener.INSERTSERVICE_BTN);
        insertServiceButton.addActionListener(customMenuListener);

        insertCompositeButton.setActionCommand(CustomMenuListener.INSERTCOMPOSITE_BTN);
        insertCompositeButton.addActionListener(customMenuListener);

        insertManagerButton.setActionCommand(CustomMenuListener.INSERTMANAGER_BTN);
        insertManagerButton.addActionListener(customMenuListener);

        createCatalogButton.setActionCommand(CustomMenuListener.CREATECATALOG_BTN);
        createCatalogButton.addActionListener(customMenuListener);

        buttons.add(insertPointOfSaleButton);
        buttons.add(createCatalogButton);
        buttons.add(insertProductButton);
        buttons.add(insertServiceButton);
        buttons.add(insertCompositeButton);
        buttons.add(modifyArticleButton);
        buttons.add(removeArticleButton);
        buttons.add(insertCategoryButton);
        buttons.add(insertSupplierButton);
        buttons.add(insertManagerButton);

        return buttons;
    }
}
