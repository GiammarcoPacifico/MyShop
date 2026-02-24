package View.Listener;

import Business.ShoppingCart;
import View.Panel.MainFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuListener implements ActionListener {
    private final MainFrame frame;
    public static final String LOGINVIEW_MENU = "loginview_menu";
    public static final String NAVIGATECATALOG_MENU = "navigatecatalog_menu";
    public static final String HOMEVIEW_MENU = "homeview_menu";
    public static final String CARTVIEW_MENU = "cartview_menu";

    public MenuListener(MainFrame frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (LOGINVIEW_MENU.equals(action)) {
            frame.showLogin();
        } else if (NAVIGATECATALOG_MENU.equals(action)) {
            frame.showCatalogPointOfSale();
        } else if (HOMEVIEW_MENU.equals(action)) {
            frame.showHome();
        } else if (CARTVIEW_MENU.equals(action)) {
            ShoppingCart shoppingCart = ShoppingCart.getInstance();
            frame.showCart();
        }
    }
}
