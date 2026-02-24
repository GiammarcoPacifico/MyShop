package View.Panel;

import View.UserInfoDecorator.UserInfo;

import javax.swing.*;
import java.util.Iterator;

public class UserInfoPanel extends JPanel {

    public UserInfoPanel(MainFrame frame, UserInfo customUserInfoDecorator) {

        JPanel infoPanel = new JPanel();
        infoPanel.setBounds(0,0,350,30);

        infoPanel.add(new JLabel("<html><h3><b>User's Info</b></h3></html>"));

        JPanel labelsPanel = new JPanel();
        labelsPanel.setBounds(20,30,350,270);

        labelsPanel.setLayout(new BoxLayout(labelsPanel, BoxLayout.Y_AXIS));

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setBounds(0,300,350,100);

        Iterator<JLabel> labelIterator = customUserInfoDecorator.getInfos().iterator();
        while (labelIterator.hasNext()) {
            labelsPanel.add(labelIterator.next());
        }

        Iterator<JButton> buttonIterator = customUserInfoDecorator.getButtons().iterator();
        while (buttonIterator.hasNext()) {
            buttonsPanel.add(buttonIterator.next());
        }

        frame.container.add(infoPanel);
        frame.container.add(labelsPanel);
        frame.container.add(buttonsPanel);
    }


}
