package View.HomeDecorator;

import View.Listener.CustomMenuListener;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class UserMenuDecorator extends CustomMenuDecorator {

    private MainFrame frame;

    private CustomMenuListener customMenuListener;

    public UserMenuDecorator(Menu menu, MainFrame frame) {
        this.menu = menu;
        this.frame = frame;
        customMenuListener = new CustomMenuListener(frame);
    }

    @Override
    public List<JButton> getButtons() {

        buttons.addAll(this.menu.getButtons());

        JButton subscribe = new JButton("Subscribe");

        subscribe.setActionCommand(CustomMenuListener.SUBSCRIBETOAPOINTOFSALE_BTN);
        subscribe.addActionListener(customMenuListener);

        buttons.add(subscribe);

        return buttons;
    }

}
