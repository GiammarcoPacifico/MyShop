package View.Listener;

import Business.SessionManager;
import Business.SubscribeToAPointOfSaleBusiness;
import DAO.*;
import Model.Articles.Supplier;
import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;
import Model.Users.User;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SubscribeToAPointOfSaleListener implements ActionListener {

    private final MainFrame frame;

    private JComboBox pointOfSaleBox;

    public final static String SUBSCRIBEPOS_BTN = "subscribepos_btn";

    public static final String SHOWCATALOG_BTN = "showcatalog_btn";
    public SubscribeToAPointOfSaleListener(MainFrame frame, JComboBox pointOfSaleBox) {
        this.frame = frame;
        this.pointOfSaleBox = pointOfSaleBox;
        fillPointOfSaleBox();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        String pointOfSaleName = (String) pointOfSaleBox.getSelectedItem();
        if (SUBSCRIBEPOS_BTN.equals(action)) {

            SubscribeToAPointOfSaleBusiness business = new SubscribeToAPointOfSaleBusiness(pointOfSaleName);
            business.execute();

            fillPointOfSaleBox();
        } else if (SHOWCATALOG_BTN.equals(action)) {
            frame.showCatalog(pointOfSaleName);
        }
    }

    private void fillPointOfSaleBox() {
        User user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER);

        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        ArrayList<PointOfSale> pointOfSales = pointOfSaleDAO.findAllNotSubscribedPointOfSale(user);
        pointOfSaleBox.removeAllItems();
        if (!pointOfSales.isEmpty()) {
            pointOfSales.forEach(p -> pointOfSaleBox.addItem(p.getName()));
        } else {
            pointOfSaleBox.addItem("No Point Of Sale Available");
        }
    }
}
