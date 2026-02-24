package View.Panel;

import View.ModifyUserInfoDecorator.ModifyUserInfo;

import javax.swing.*;
import java.awt.*;
import java.util.Iterator;

public class ModifyUserInfoPanel extends JPanel {
    public ModifyUserInfoPanel(MainFrame frame, ModifyUserInfo modifyCustomerInfoPanel) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 400, 400);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel("<html><h3><b>Modify User's Info</b><h3></html>");

        Iterator<JLabel> labelIterator = modifyCustomerInfoPanel.getLabels().iterator();
        Iterator<JTextField> fieldIterator = modifyCustomerInfoPanel.getTextFields().iterator();
        Iterator<JButton> buttonIterator = modifyCustomerInfoPanel.getButtons().iterator();

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(infoLabel, gbc);
        //
        gbc.gridwidth = 1;
        //
        gbc.gridy = 1;
        while (labelIterator.hasNext() && fieldIterator.hasNext()) {
            gbc.gridx = 0;
            gbc.insets = new Insets(5, 0, 0, 5);
            gbc.anchor = GridBagConstraints.LINE_END;
            formPanel.add(labelIterator.next(), gbc);

            gbc.gridx = 1;
            gbc.insets = new Insets(5, 0, 0, 0);
            gbc.anchor = GridBagConstraints.LINE_START;
            formPanel.add(fieldIterator.next(), gbc);

            gbc.gridy++;
        }
        int y = gbc.gridy;

        gbc.gridx = -1;
        while (buttonIterator.hasNext()) {
            gbc.gridy = 0;
            gbc.gridx++;
            buttonFormPanel.add(buttonIterator.next());
        }

        gbc.gridy = y++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonFormPanel, gbc);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
