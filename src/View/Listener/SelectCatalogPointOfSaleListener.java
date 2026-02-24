package View.Listener;

import Business.SessionManager;
import DAO.IPointOfSaleDAO;
import DAO.IUserDAO;
import DAO.PointOfSaleDAO;
import DAO.UserDAO;
import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;
import Model.Users.User;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SelectCatalogPointOfSaleListener implements ActionListener {

    private final MainFrame frame;

    private JComboBox pointOfSaleBox;

    ArrayList<PointOfSale> pointOfSales;

    public static final String SELECTPOINTOFSALE_BTN = "selectpointofsale_btn";

    public static final String ADDPRODUCTTOCATALOG_BTN = "addproducttocatalog_btn";

    public static final String ADDSERVICETOCATALOG_BTN = "addservicecatalog_btn";

    public SelectCatalogPointOfSaleListener(MainFrame frame, JComboBox pointOfSaleBox) {
        this.frame = frame;
        this.pointOfSaleBox = pointOfSaleBox;
        fillPointOfSaleBox();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();
        String pointOfSaleName = (String) pointOfSaleBox.getSelectedItem();
        PointOfSale pointOfSale = pointOfSaleDAO.findByName(pointOfSaleName);
        if (SELECTPOINTOFSALE_BTN.equals(action)) {
            frame.showCatalog(pointOfSale.getName());
        } else if (ADDPRODUCTTOCATALOG_BTN.equals(action)) {
            frame.showInsertCatalog(pointOfSale.getName(), "Product");
        } else if (ADDSERVICETOCATALOG_BTN.equals(action)) {
            frame.showInsertCatalog(pointOfSale.getName(), "Service");
        }
    }

    private void fillPointOfSaleBox() {
        IPointOfSaleDAO pointOfSaleDAO = PointOfSaleDAO.getInstance();

        User user = null;
        if (SessionManager.getSession().get(SessionManager.LOGGED_USER) != null) {
            user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER);
        }
        pointOfSales = pointOfSaleDAO.findAll();
        IUserDAO userDAO = UserDAO.getInstance();
        if (user != null) {
            if (userDAO.isCustomer(user.getUsername())) {
                pointOfSales = pointOfSaleDAO.findAllSubscribedPointOfSale(user);
            }
        }

        pointOfSaleBox.removeAllItems();

        if (pointOfSales.isEmpty()) {
            pointOfSaleBox.addItem("No Point Of Sales Available");
        } else {
            for (PointOfSale pointOfSale: pointOfSales) {
                pointOfSaleBox.addItem(pointOfSale.getName());
            }
        }

    }
}
