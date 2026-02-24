package View.HomeDecorator;

import View.Listener.CustomMenuListener;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class ManagerMenuDecorator extends CustomMenuDecorator {
    private MainFrame frame;

    private CustomMenuListener customMenuListener;

    public ManagerMenuDecorator(Menu menu, MainFrame frame) {
        this.menu = menu;
        this.frame = frame;
        customMenuListener = new CustomMenuListener(frame);
    }

    @Override
    public List<JButton> getButtons() {

        buttons.addAll(this.menu.getButtons());

        JButton sendEmailButton = new JButton("Send Email");

        sendEmailButton.setActionCommand(CustomMenuListener.SENDEMAIL_BTN);
        sendEmailButton.addActionListener(customMenuListener);

        JButton checkCustomersButton = new JButton("Check Customers");

        checkCustomersButton.setActionCommand(CustomMenuListener.CHECKCUSTOMERS_BTN);
        checkCustomersButton.addActionListener(customMenuListener);

        JButton manageCatalogButton = new JButton("Manage Catalog");

        manageCatalogButton.setActionCommand(CustomMenuListener.MANAGECATALOG_BTN);
        manageCatalogButton.addActionListener(customMenuListener);

        buttons.add(sendEmailButton);
        buttons.add(checkCustomersButton);
        buttons.add(manageCatalogButton);

        return buttons;
    }
}
