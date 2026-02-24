package View.Listener;

import DAO.CommentDAO;
import DAO.ICommentDAO;
import Model.Articles.Product.IProduct;
import Model.Comment;
import Model.Users.Customer;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;

public class InsertCommentListener implements ActionListener {
    public static final String INSERTCOMMENT_BTN = "INSERTCOMMENT_BTN";
    MainFrame frame;
    IProduct product;
    Customer customer;
    JTextArea contentArea;
    JComboBox scoreBox;

    public InsertCommentListener(MainFrame frame, IProduct product, Customer customer, JTextArea contentArea, JComboBox scoreBox) {
        this.frame = frame;
        this.product = product;
        this.customer = customer;
        this.contentArea = contentArea;
        this.scoreBox = scoreBox;
        fillScoreBox();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        String content = contentArea.getText();
        String score = String.valueOf(scoreBox.getSelectedItem());
        if (INSERTCOMMENT_BTN.equals(action)) {
            ICommentDAO commentDAO = CommentDAO.getInstance();
            Date date = Date.from(Instant.now());
            Comment comment = new Comment(content, date, Comment.ScoreValue.valueOf(score), product, customer);
            if (commentDAO.add(comment) == 1) {
                JOptionPane.showMessageDialog(null, "Comment Added");
            } else {
                JOptionPane.showMessageDialog(null, "Comment Not Added");
            }
        }
    }

    private void fillScoreBox() {
        scoreBox.setModel(new DefaultComboBoxModel<>(Comment.ScoreValue.values()));
    }

}
