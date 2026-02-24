package View.Panel;

import Business.SessionManager;
import Business.ShoppingCart;
import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Articles.Product.IProduct;
import Model.PointOfSale.PointOfSale;
import Model.Users.Admin;
import Model.Users.Customer;
import Model.Users.Manager;
import Model.Users.User;
import View.CatalogDecorator.CartFormDecorator;
import View.CatalogDecorator.*;
import View.HomeDecorator.*;
import View.HomeDecorator.Menu;
import View.InsertArticleDecorator.InsertArticleForm;
import View.InsertArticleDecorator.InsertArticleFormDecorator;
import View.InsertArticleDecorator.InsertProductFormDecorator;
import View.InsertArticleDecorator.InsertServiceFormDecorator;
import View.Listener.MenuListener;
import View.ModifyArticleDecorator.ModifyArticleForm;
import View.ModifyArticleDecorator.ModifyArticleFormDecorator;
import View.ModifyArticleDecorator.ModifyProductFormDecorator;
import View.ModifyArticleDecorator.ModifyServiceFormDecorator;
import View.ModifyUserInfoDecorator.*;
import View.UserInfoDecorator.*;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private static MainFrame instance = new MainFrame();

    protected Container container = this.getContentPane();
    protected JMenuBar menuBar;
    protected JMenu menuFile;
    protected MenuListener menuListener = new MenuListener(this);
    protected boolean addHome = false;

    public static MainFrame getInstance() {
        return instance;
    }

    private MainFrame() {

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        try {
            this.setIconImage(ImageIO.read(new File(".idea/resources/myshop_icon.png")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        menuFile = new JMenu("Browse");
        menuBar.add(menuFile);

        JMenuItem loginItem = new JMenuItem("Login", new ImageIcon(".idea/resources/login_icon.png"));
        loginItem.addActionListener(menuListener);
        loginItem.setActionCommand(menuListener.LOGINVIEW_MENU);
        menuFile.add(loginItem);

        JMenuItem browse = new JMenuItem("Catalog", new ImageIcon(".idea/resources/catalog_icon.png"));
        browse.addActionListener(menuListener);
        browse.setActionCommand(menuListener.NAVIGATECATALOG_MENU);
        menuFile.add(browse);

        showLogin();

        this.setVisible(true);
    }

    public void showLogin() {
        container.removeAll();
        this.setTitle("Access view");
        this.setSize(300, 200);

        SessionManager.deleteSession();
        ShoppingCart.deleteSession();

        menuFile.getItem(0).setText("Login");
        menuFile.getItem(0).setIcon(new ImageIcon(".idea/resources/login_icon.png"));

        if (menuFile.getItemCount() > 2) {
            while (menuFile.getItemCount() > 2) {
                menuFile.remove(menuFile.getItemCount() - 1);
            }
            addHome = false;
        }

        container.add(new LoginPanel(this));

        repaint();
        validate();
    }


    public void showRegistration() {
        container.removeAll();
        this.setTitle("Registration view");
        this.setSize(500, 400);

        container.add(new SignUpPanel(this));

        repaint();
        validate();
    }


    public void showCatalog(String pointOfSaleName) {
        container.removeAll();
        this.setTitle("Catalog view");
        this.setSize(800,600);

        TableForm tableForm =  new BaseCatalogFrom(this);

        User user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER);

        IUserDAO userDAO = UserDAO.getInstance();
        if (user instanceof Customer && userDAO.isCustomerSubscribed(user.getId(), pointOfSaleName)) {
            TableForm customerTableForm = new CustomerTableFormDecorator(tableForm, this, pointOfSaleName);
            container.add(new CatalogPanel(this, customerTableForm));
        } else {
            TableForm guestTableForm = new GuestTableFormDecorator(tableForm, this, pointOfSaleName);
            container.add(new CatalogPanel(this, guestTableForm));
        }

        repaint();
        validate();
    }

    public void showHome() {
        container.removeAll();

        this.setSize(1200,800);

        User user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER);
        Menu guestMenu = new GuestMenu(this);

        if (!addHome) {
            JMenuItem homeItem = new JMenuItem("Home", new ImageIcon(".idea/resources/home_icon.png"));
            homeItem.addActionListener(menuListener);
            homeItem.setActionCommand(menuListener.HOMEVIEW_MENU);
            menuFile.add(homeItem);

            addHome = true;
            menuFile.getItem(0).setText("Logout");
            menuFile.getItem(0).setIcon(new ImageIcon(".idea/resources/logout_icon.png"));
        }

        if (user instanceof Customer) {
            Customer customer = (Customer) user;
            System.out.println(customer.getStatus().toString());
            if (customer.getStatus() != Customer.Status.OK) {
                JOptionPane.showMessageDialog(null, "Access denied because your account is blocked!");
                this.showLogin();
            } else {
                this.setTitle("Customer home view");
                if (menuFile.getItemCount() == 3) {
                    JMenuItem cartItem = new JMenuItem("Cart", new ImageIcon(".idea/resources/cart_icon.png"));
                    cartItem.addActionListener(menuListener);
                    cartItem.setActionCommand(menuListener.CARTVIEW_MENU);
                    menuFile.add(cartItem);
                }

                Menu customerMenu = new CustomerMenuDecorator(guestMenu, this);
                container.add(new HomePanel(this, customerMenu, user));
            }
        } else if (user instanceof Manager) {
            this.setTitle("Manager home view");
            Menu managerMenu = new ManagerMenuDecorator(guestMenu, this);
            container.add(new HomePanel(this, managerMenu, user));
        } else if (user instanceof Admin) {
            this.setTitle("Admin home view");
            Menu adminMenu = new AdminMenuDecorator(guestMenu, this);
            container.add(new HomePanel(this, adminMenu, user));
        } else {
            this.setTitle("User home view");
            Menu userMenu = new UserMenuDecorator(guestMenu, this);
            container.add(new HomePanel(this, userMenu, user));
        }

        repaint();
        validate();
    }

    public void showProductPanel(String productName, PointOfSale pointOfSale) {
        container.removeAll();
        this.setSize(1200,1000);
        this.setTitle(productName);

        container.add(new ProductPanel(productName, pointOfSale, this));

        repaint();
        validate();
    }

    public void showInsertManager(){
        container.removeAll();
        this.setSize(400, 200);
        this.setTitle("Insert New Manager");

        this.add(new InsertManagerPanel(this));

        repaint();
        validate();
    }

    public void showEmailSender() {
        container.removeAll();
        this.setSize(500,450);
        this.setTitle("Email Sender");

        container.add(new EmailPanel(this));

        repaint();
        validate();
    }

    public void showInsertPointOfSale() {
        container.removeAll();
        this.setSize(400,250);
        this.setTitle("Insert Point of Sale");

        container.add(new InsertPointOfSalePanel(this));

        repaint();
        validate();
    }

    public void showRemoveArticles() {
        container.removeAll();
        this.setSize(800,600);
        this.setTitle("Remove Articles View");

        TableForm tableForm = new BaseCatalogFrom(this);

        TableForm removeProductTableForm = new RemoveArticleTableFormDecorator(tableForm, this);
        container.add(new CatalogPanel(this, removeProductTableForm));

        repaint();
        validate();
    }

    public void showUserInfos() {
        container.removeAll();
        this.setSize(350,400);
        this.setTitle("User's info view");

        User user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER);
        UserInfo userInfo = new GuestInfo(this, user);

        if (user instanceof Customer) {
            UserInfo customerInfoPanel = new CustomerInfoPanelDecorator(this, userInfo,(Customer) user);
            container.add(new UserInfoPanel(this, customerInfoPanel));
        } else if (user instanceof Manager) {
            UserInfo managerInfoPanel = new ManagerInfoPanelDecorator(this, userInfo,(Manager) user);
            container.add(new UserInfoPanel(this, managerInfoPanel));
        } else if (user instanceof Admin) {
            UserInfo adminInfoPanel = new AdminInfoPanelDecorator(this, userInfo,(Admin) user);
            container.add(new UserInfoPanel(this, adminInfoPanel));
        } else {
            container.add(new UserInfoPanel(this, userInfo));
        }

        repaint();
        validate();
    }

    public void showInsertSupplier() {
        container.removeAll();
        this.setSize(400,250);
        this.setTitle("Insert Supplier");

        this.add(new InsertSupplierPanel(this));

        repaint();
        validate();
    }

    public void showModifyUserInfo(User user) {
        container.removeAll();
        this.setSize(400,400);
        this.setTitle("Registration Screen");

        ModifyUserInfo modifyUserInfo = new ModifyGuestInfo(this, user);

        if (user instanceof Customer) {
            ModifyUserInfo modifyCustomerInfoPanel = new ModifyCustomerInfoPanelDecorator(this, modifyUserInfo, (Customer) user);
            container.add(new ModifyUserInfoPanel(this, modifyCustomerInfoPanel));
        } else if (user instanceof Manager) {
            ModifyUserInfo modifyManagerInfoPanel = new ModifyManagerInfoPanelDecorator(this, modifyUserInfo, (Manager) user);
            container.add(new ModifyUserInfoPanel(this, modifyManagerInfoPanel));
        } else if (user instanceof Admin) {
            ModifyUserInfo modifyAdminInfoPanel = new ModifyAdminInfoPanelDecorator(this, modifyUserInfo, (Admin) user);
            container.add(new ModifyUserInfoPanel(this, modifyAdminInfoPanel));
        } else {
            container.add(new ModifyUserInfoPanel(this, modifyUserInfo));
        }

        repaint();
        validate();
    }

    public void checkCustomers() {
        container.removeAll();
        this.setSize(550,400);
        this.setTitle("List of Customers");

        User user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER);
        container.add(new CheckCustomerPanel(this,(Manager) user));

        repaint();
        validate();
    }

    public void showCart() {
        container.removeAll();
        this.setSize(600,600);
        this.setTitle("Shopping Cart");

        TableForm tableForm =  new BaseCatalogFrom(this);

        TableForm cartForm = new CartFormDecorator(tableForm, this);
        container.add(new CartPanel(this, cartForm));

        repaint();
        validate();
    }

    public void showOrders() {
        container.removeAll();
        this.setSize(800,600);
        this.setTitle("Orders");

        container.add(new OrdersPanel(this));

        repaint();
        validate();
    }

    public void showInsertCategory() {
        container.removeAll();
        this.setSize(400, 200);
        this.setTitle("Insert Category View");

        container.add(new InsertCategoryPanel(this) );

        repaint();
        validate();
    }

    public void showOrderEntries(int idOrder) {
        container.removeAll();
        this.setSize(600,600);
        this.setTitle("OrderEntries");

        container.add(new OrderEntriesPanel(this, idOrder));

        repaint();
        validate();
    }

    public void showInsertProduct() {
        container.removeAll();
        this.setSize(500,450);
        this.setTitle("Insert Product");

        InsertArticleForm insertArticleForm = new InsertArticleFormDecorator(this);

        InsertArticleForm insertProductForm = new InsertProductFormDecorator(this, insertArticleForm);
        container.add(new InsertArticlePanel(this, insertProductForm));

        repaint();
        validate();
    }

    public void showInsertService() {
        container.removeAll();
        this.setSize(500, 450);
        this.setTitle("Insert Service");

        InsertArticleForm insertArticleForm = new InsertArticleFormDecorator(this);

        InsertArticleForm insertServiceForm = new InsertServiceFormDecorator(this, insertArticleForm);
        container.add(new InsertArticlePanel(this, insertServiceForm));

        repaint();
        validate();
    }

    public void showCatalogForComposite() {
        container.removeAll();
        this.setSize(800, 600);
        this.setTitle("Insert Composite");

        TableForm tableForm = new BaseCatalogFrom(this);

        TableForm selectProductForComposite = new CompositeTableFormDecorator(tableForm, this);
        container.add(new CatalogPanel(this, selectProductForComposite));

        repaint();
        validate();
    }

    public void showModifyCatalogArticle() {
        container.removeAll();
        this.setSize(800,600);
        this.setTitle("Modify Article View");

        TableForm tableForm = new BaseCatalogFrom(this);

        TableForm modifyArticleTableForm = new ModifyArticleTableFormDecorator(tableForm, this);
        container.add(new CatalogPanel(this, modifyArticleTableForm));

        repaint();
        validate();
    }

    public void showModifyProduct(String productName) {
        container.removeAll();
        this.setSize(500,500);
        this.setTitle("Modify Product View");

        ModifyArticleForm modifyArticleForm = new ModifyArticleFormDecorator(this, productName);

        ModifyArticleForm modifyProductForm = new ModifyProductFormDecorator(this, modifyArticleForm);
        container.add(new ModifyArticlePanel(this, modifyProductForm, productName));

        repaint();
        validate();
    }

    public void showModifyService(String serviceName) {
        container.removeAll();
        this.setSize(500, 500);
        this.setTitle("Modify Service View");

        ModifyArticleForm modifyArticleForm = new ModifyArticleFormDecorator(this, serviceName);

        ModifyArticleForm modifyServiceForm = new ModifyServiceFormDecorator(this, modifyArticleForm);
        container.add(new ModifyArticlePanel(this, modifyServiceForm, serviceName));

        repaint();
        validate();
    }

    public void showSelectCatalogPointOfSale() {
        container.removeAll();
        this.setSize(400,200);
        this.setTitle("Select Point Of Sale's Catalog");

        container.add(new SelectCatalogPointOfSalePanel(this));

        repaint();
        validate();
    }

    public void showInsertCatalog(String pointOfSaleName, String articleType) {
        container.removeAll();
        this.setTitle("Insert Catalog View");
        this.setSize(800,600);

        TableForm tableForm = new BaseCatalogFrom(this);

        if (articleType.equals("Product")){
            TableForm adminTableFormDecorator = new AdminProductTableFormDecorator(tableForm, this, pointOfSaleName);
            container.add(new CatalogPanel(this, adminTableFormDecorator));
        } else if (articleType.equals("Service")) {
            TableForm adminTableFormDecorator = new AdminServiceTableFormDecorator(tableForm, this, pointOfSaleName);
            container.add(new CatalogPanel(this, adminTableFormDecorator));
        }

        repaint();
        validate();
    }

    public void showSubscribeToAPointOfSale() {
        container.removeAll();
        this.setSize(400,200);
        this.setTitle("Select Point Of Sale to Subscribe View");

        container.add(new SubscribeToAPointOfSalePanel(this));

        repaint();
        validate();
    }

    public void showCatalogPointOfSale() {
        container.removeAll();
        this.setSize(400,200);
        this.setTitle("Select Point Of Sale View");

        container.add(new SelectPointOfSalePanel(this));

        repaint();
        validate();
    }

    public void showManagerCatalog() {
        container.removeAll();
        this.setSize(800,600);
        this.setTitle("Manage Catalog View");

        TableForm tableForm = new BaseCatalogFrom(this);

        TableForm managerCatalogFormDecorator = new ManagerCatalogFormDecorator(tableForm, this);
        container.add(new CatalogPanel(this, managerCatalogFormDecorator));

        repaint();
        validate();
    }

    public void showInsertComment(IProduct product, Customer customer) {
        container.removeAll();
        this.setSize(500,400);
        this.setTitle("Insert Comment View");

        container.add(new InsertCommentPanel(this, product, customer));

        repaint();
        validate();
    }

    public void showInsertComposite(ArrayList<Integer> selectedProducts) {
        container.removeAll();
        this.setSize(500, 450);
        this.setTitle("Insert Composite");

        InsertArticleForm insertArticleForm = new InsertArticleFormDecorator(this);

        InsertArticleForm insertProductForm = new InsertProductFormDecorator(this, insertArticleForm);

        container.add(new InsertCompositePanel(this, insertProductForm, selectedProducts));

        repaint();
        validate();
    }


}


