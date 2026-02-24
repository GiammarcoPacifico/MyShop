package View.Panel;

import View.Listener.SelectCatalogPointOfSaleListener;

import javax.swing.*;
import java.awt.*;

public class SelectCatalogPointOfSalePanel extends JPanel {

    JComboBox pointOfSaleBox;
    public SelectCatalogPointOfSalePanel(MainFrame frame) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 400, 200);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel("<html><h3><b>Select the point of sale to create its catalog!</b><h3></html>");

        pointOfSaleBox = new JComboBox<>();

        JButton addProductButton = new JButton("Add Products");
        JButton addServiceButton = new JButton("Add Services");

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(infoLabel, gbc);
        //
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(pointOfSaleBox, gbc);
        //
        gbc.gridwidth = 1;
        //
        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        buttonFormPanel.add(addProductButton, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        buttonFormPanel.add(addServiceButton, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonFormPanel, gbc);

        SelectCatalogPointOfSaleListener selectCatalogPointOfSaleListener = new SelectCatalogPointOfSaleListener(frame, pointOfSaleBox);

        addProductButton.setActionCommand(SelectCatalogPointOfSaleListener.ADDPRODUCTTOCATALOG_BTN);
        addProductButton.addActionListener(selectCatalogPointOfSaleListener);

        addServiceButton.setActionCommand(SelectCatalogPointOfSaleListener.ADDSERVICETOCATALOG_BTN);
        addServiceButton.addActionListener(selectCatalogPointOfSaleListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
