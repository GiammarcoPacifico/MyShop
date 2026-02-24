package View.HomeDecorator;

import View.Listener.CustomMenuListener;
import View.Panel.MainFrame;

import javax.swing.*;

public class GuestMenu extends Menu {

    private MainFrame frame;

    public GuestMenu(MainFrame frame) {
        this.frame = frame;

        JButton showCatalog = new JButton("Show Catalog");
        JButton showInfo = new JButton("Show User's Info");

        CustomMenuListener customMenuListener = new CustomMenuListener(frame);

        showCatalog.setActionCommand(CustomMenuListener.BROWSECATALOG_BTN);
        showCatalog.addActionListener(customMenuListener);

        showInfo.setActionCommand(CustomMenuListener.SHOWUSERINFO_BTN);
        showInfo.addActionListener(customMenuListener);

        buttons.add(showCatalog);
        buttons.add(showInfo);
    }

}
