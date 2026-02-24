package View.HomeDecorator;

import View.Listener.CustomMenuListener;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class CustomerMenuDecorator extends CustomMenuDecorator {

    private MainFrame frame;

    private CustomMenuListener customMenuListener;

    public CustomerMenuDecorator(Menu menu, MainFrame frame) {
        this.menu = menu;
        this.frame = frame;
        customMenuListener = new CustomMenuListener(frame);
    }

    @Override
    public List<JButton> getButtons() {

        buttons.addAll(this.menu.getButtons());

        JButton cart = new JButton("Cart");

        cart.setActionCommand(CustomMenuListener.SHOWCART_BTN);
        cart.addActionListener(customMenuListener);

        JButton orderLists = new JButton("My lists");

        orderLists.setActionCommand(CustomMenuListener.SHOWORDERS_BTN);
        orderLists.addActionListener(customMenuListener);

        JButton subscribe = new JButton("Subscribe");

        subscribe.setActionCommand(CustomMenuListener.SUBSCRIBETOAPOINTOFSALE_BTN);
        subscribe.addActionListener(customMenuListener);

        //action command, listener...
        buttons.add(orderLists);
        buttons.add(cart);
        buttons.add(subscribe);

        return buttons;
    }
}
