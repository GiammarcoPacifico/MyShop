package View.Panel;

import Model.Users.User;
import View.HomeDecorator.Menu;


import javax.swing.*;
import java.util.Iterator;

public class HomePanel extends JPanel {
    public <T extends User> HomePanel(MainFrame frame, Menu customMenu, T user) {
        JPanel infoPanel = new JPanel();
        infoPanel.setBounds(0,0,1200,35);

        JPanel buttons = new JPanel();
        buttons.setBounds(0,35,1200,765);

        infoPanel.add(new JLabel("<html><h3><b>Welcome " + user.getUsername() + " &lt;" + user.getClass().toString().substring(18) + "&gt;</b></h3></html>"));

        Iterator<JButton> iterator = customMenu.getButtons().iterator();
        while (iterator.hasNext()) {
            buttons.add(iterator.next());
        }

        frame.container.add(infoPanel);
        frame.container.add(buttons);
    }
}
