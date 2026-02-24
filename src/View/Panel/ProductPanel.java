package View.Panel;

import Business.SessionManager;
import DAO.*;
import Model.Articles.Product.IProduct;
import Business.CartEntry;
import Model.Comment;
import Model.PointOfSale.PointOfSale;
import Model.Response;
import Business.ShoppingCart;
import Model.Users.Customer;
import Model.Users.User;
import View.Listener.AddCommentListener;

import javax.imageio.ImageIO;
import javax.print.attribute.standard.JobName;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Blob;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductPanel extends JPanel {

    public ProductPanel(String productName, PointOfSale pointOfSale, MainFrame frame) {

        IArticleDAO articleDAO = ArticleDAO.getInstance();
        IProduct product = articleDAO.findProductByName(productName);
        IUserDAO userDAO = UserDAO.getInstance();

        User user = null;

        ICommentDAO commentDAO = CommentDAO.getInstance();
        IResponseDAO responseDAO = ResponseDAO.getInstance();
        ArrayList<Comment> comments = commentDAO.findAllByProductId(product.getIdArticle());

        Blob blob = product.getImage();
        InputStream in = null;
        try {
            in = blob.getBinaryStream();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        BufferedImage image = null;
        try {
            image = ImageIO.read(in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String spacer = "-";

        JPanel panel1 = new JPanel();
        panel1.setBounds(0,0,300,200);

        JPanel subPanel1 = new JPanel();
        subPanel1.setBounds(300, 0, 300, 200);
        JPanel subPanel2 = new JPanel();
        subPanel2.setBounds(0, 200, 600, 200);

        JPanel panel2 = new JPanel();
        panel2.setBackground(Color.darkGray);
        panel2.setBounds(600,0,600,400);

        JPanel panel3 = new JPanel();
        panel3.setBackground(Color.lightGray);
        panel3.setBounds(0,400,1200,600);

        JLabel articleNameLabel = new JLabel("<html><h3><b>Name: " + product.getName() + "</b></h3></html>");
        JLabel articlePriceLabel = new JLabel("<html><h3><b>Price: " + product.getPrice() + "€</b></h3></html>");
        JLabel articleDescriptionLabel = new JLabel("<html><h3><b>Description: " + product.getDescription() + "</b></h3></html>");
        JLabel articleCategoryLabel = new JLabel("<html><h3><b>Category: " + product.getCategory().getName() + "</b></h3></html>");
        JLabel articleSupplierLabel = new JLabel("<html><h3><b>Supplier: " + product.getSupplier().getName() + "</b></h3></html>");

        JLabel titleLabel = new JLabel("<html><h2><b>COMMENTS:</b></h2></html>");

        JLabel picLabel = new JLabel();
        picLabel.setSize(300, 300);
        Image dImage = image.getScaledInstance(picLabel.getWidth(), picLabel.getHeight(), Image.SCALE_SMOOTH);
        ImageIcon imageIcon = new ImageIcon(dImage);
        picLabel.setIcon(imageIcon);

        panel1.setLayout(new BoxLayout(panel1, BoxLayout.Y_AXIS));

        panel1.add(Box.createRigidArea(new Dimension(0,20)));
        panel1.add(articleNameLabel);

        panel1.add(Box.createRigidArea(new Dimension(20,0)));
        panel1.add(articlePriceLabel);

        panel1.add(Box.createRigidArea(new Dimension(20,0)));
        panel1.add(articleCategoryLabel);

        panel1.add(Box.createRigidArea(new Dimension(20,0)));
        panel1.add(articleSupplierLabel);

        subPanel1.setLayout(new BoxLayout(subPanel1, BoxLayout.Y_AXIS));

        subPanel1.add(Box.createRigidArea(new Dimension(0,20)));
        subPanel1.add(articleDescriptionLabel);

        subPanel2.setLayout(new BoxLayout(subPanel2, BoxLayout.Y_AXIS));


        if (SessionManager.getSession().get(SessionManager.LOGGED_USER) != null) {
            user = (User) SessionManager.getSession().get(SessionManager.LOGGED_USER);
            if (userDAO.isCustomer(user.getUsername()) && userDAO.isCustomerSubscribed(user.getId(), pointOfSale.getName())) {

                JButton addToCartButton = new JButton("<html><h3><b>Add to cart</b></h3></html>");

                addToCartButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        CartEntry cartEntry = new CartEntry(product, 1);
                        ShoppingCart.getInstance().addArticle(cartEntry);
                    }
                });

                subPanel2.add(addToCartButton);

                if (userDAO.hasCustomerBoughtArticle((Customer) user, product)) {
                    User finalUser = user;

                    JButton addCommentButton = new JButton("<html><h3><b>Add comment</b></h3></html>");

                    addCommentButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            frame.showInsertComment(product, (Customer) finalUser);
                        }
                    });
                    subPanel2.add(addCommentButton);
                }
            }
        }
        panel2.setLayout(new BoxLayout(panel2, BoxLayout.X_AXIS));

        panel2.add(Box.createRigidArea(new Dimension(150, 25)));
        panel2.add(picLabel);

        panel3.setLayout(new BoxLayout(panel3, BoxLayout.Y_AXIS));

        panel3.add(titleLabel);

        for (Comment comment : comments) {
            ArrayList<Response> responses = responseDAO.findAllAnswerOfAComment(comment.getId());
            JLabel commentLabel = new JLabel("<html><h3><b>" + comment.toStringHtml() + "</b></h3></html>");
            panel3.add(commentLabel);
            for (Response response : responses) {
                JLabel responseLabel = new JLabel("<html><h3><b>" + response.toStringHtml() + "</b></h3></html>");
                panel3.add(Box.createRigidArea(new Dimension(0, 5)));
                panel3.add(responseLabel);
            }
            for (int i = 0; i < 1000; i++) {
                spacer += "-";
            }
            panel3.add(new JLabel(spacer));

        }

        frame.container.add(panel1);

        frame.container.add(subPanel1);
        frame.container.add(subPanel2);

        frame.container.add(panel2);
        frame.container.add(panel3);

    }
}
