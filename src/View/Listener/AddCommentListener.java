package View.Listener;

import Model.Articles.Product.IProduct;
import Model.Users.Customer;
import Model.Users.User;
import View.Panel.MainFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddCommentListener implements ActionListener {

    private MainFrame frame;

    IProduct product;

    Customer customer;
    public AddCommentListener(MainFrame frame, IProduct product, Customer customer) {
        this.frame = frame;
        this.product = product;
        this.customer = customer;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
