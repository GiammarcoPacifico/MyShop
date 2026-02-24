package View.Listener;

import Business.SessionManager;
import View.Panel.MainFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CustomMenuListener implements ActionListener {


    private final MainFrame frame;
    public static final String BROWSECATALOG_BTN = "browsecatalog_btn";
    public static final String SHOWCART_BTN = "showcart_btn";
    public static final String SHOWUSERINFO_BTN = "showuserinfo_btn";
    public static final String SHOWORDERS_BTN = "showorders_btn";

    public static final String SUBSCRIBETOAPOINTOFSALE_BTN = "subscribetoapointofsale_btn";

    public static final String INSERTPOINTOFSALE_BTN = "insertpointofsale_btn";

    public static final String INSERTPRODUCT_BTN = "insertproduct_btn";

    public static final String INSERTCOMPOSITE_BTN = "insertcomposite_btn";

    public static final String MODIFYCATALOGARTICLE_BTN = "modifycatalogarticle_btn";

    public static final String DELETEPRODUCT_BTN = "deleteproduct_btn";

    public static final String INSERTCATEGORY_BTN = "insertcategory_btn";

    public static final String INSERTSUPPLIER_BTN = "insertsupplier_btn";

    public static final String INSERTSERVICE_BTN = "insertservice_btn";

    public static final String INSERTMANAGER_BTN = "insertmanager_btn";

    public static final String SENDEMAIL_BTN = "sendemail_btn";

    public static final String CHECKCUSTOMERS_BTN = "checkcustomers_btn";

    public static final String CREATECATALOG_BTN = "createcatalog_btn";

    public static final String MANAGECATALOG_BTN = "managecatalog_btn";

    public CustomMenuListener(MainFrame frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (BROWSECATALOG_BTN.equals(action)) {
            frame.showCatalogPointOfSale();
        } else if (SUBSCRIBETOAPOINTOFSALE_BTN.equals(action)) {
            frame.showSubscribeToAPointOfSale();
        } else if (SHOWUSERINFO_BTN.equals(action)) {
            frame.showUserInfos();
            System.out.println(SessionManager.getSession().get(SessionManager.LOGGED_USER));
        } else if (INSERTPOINTOFSALE_BTN.equals(action)) {
            frame.showInsertPointOfSale();
        } else if (INSERTPRODUCT_BTN.equals(action)) {
            frame.showInsertProduct();
        } else if (INSERTCOMPOSITE_BTN.equals(action)) {
            frame.showCatalogForComposite();
        } else if (MODIFYCATALOGARTICLE_BTN.equals(action)) {
            frame.showModifyCatalogArticle();
        } else if (DELETEPRODUCT_BTN.equals(action)) {
            frame.showRemoveArticles();
        } else if (INSERTCATEGORY_BTN.equals(action)) {
            frame.showInsertCategory();
        } else if (INSERTSUPPLIER_BTN.equals(action)) {
            frame.showInsertSupplier();
        } else if (INSERTSERVICE_BTN.equals(action)) {
            frame.showInsertService();
        } else if (INSERTMANAGER_BTN.equals(action)) {
            frame.showInsertManager();
        } else if (SENDEMAIL_BTN.equals(action)) {
            frame.showEmailSender();
        } else if (CHECKCUSTOMERS_BTN.equals(action)) {
            frame.checkCustomers();
        } else if (SHOWCART_BTN.equals(action)) {
            frame.showCart();
        } else if (SHOWORDERS_BTN.equals(action)) {
            frame.showOrders();
        } else if (CREATECATALOG_BTN.equals(action)) {
            frame.showSelectCatalogPointOfSale();
        } else if (MANAGECATALOG_BTN.equals(action)) {
            frame.showManagerCatalog();
        }
    }
}
