package View.Panel;

import View.Listener.SubscribeToAPointOfSaleListener;

import javax.swing.*;
import java.awt.*;

public class SubscribeToAPointOfSalePanel extends JPanel {

    JComboBox pointOfSaleBox;

    public SubscribeToAPointOfSalePanel(MainFrame frame) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 400, 200);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel("<html><h3><b>Select a Point Of Sale to subscribe to the system</b></h3></html>");

        pointOfSaleBox = new JComboBox();
        pointOfSaleBox.setSize(new Dimension(10,5));

        JButton showCatalog = new JButton("Show Catalog");
        JButton subscribe = new JButton("Subscribe");

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridwidth = 2;
        //
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(infoLabel, gbc);
        //
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(pointOfSaleBox, gbc);
        //
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        buttonFormPanel.add(showCatalog, gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        buttonFormPanel.add(subscribe, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonFormPanel, gbc);

        SubscribeToAPointOfSaleListener subscribeToAPointOfSaleListener = new SubscribeToAPointOfSaleListener(frame, pointOfSaleBox);

        showCatalog.setActionCommand(SubscribeToAPointOfSaleListener.SHOWCATALOG_BTN);
        showCatalog.addActionListener(subscribeToAPointOfSaleListener);

        subscribe.setActionCommand(SubscribeToAPointOfSaleListener.SUBSCRIBEPOS_BTN);
        subscribe.addActionListener(subscribeToAPointOfSaleListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
