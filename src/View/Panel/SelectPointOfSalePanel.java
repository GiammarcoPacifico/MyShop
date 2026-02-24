package View.Panel;

import View.Listener.SelectCatalogPointOfSaleListener;

import javax.swing.*;
import java.awt.*;

public class SelectPointOfSalePanel extends JPanel {

    JComboBox pointOfSaleBox;

    public SelectPointOfSalePanel(MainFrame frame) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 400, 200);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JLabel infoLabel = new JLabel("<html><h3><b>Select a Point Of Sale to check its catalog</b><h3></html>");

        pointOfSaleBox = new JComboBox();

        JButton showCatalog = new JButton("Show Catalog");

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
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(pointOfSaleBox, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(showCatalog, gbc);

        SelectCatalogPointOfSaleListener selectCatalogPointOfSaleListener = new SelectCatalogPointOfSaleListener(frame, pointOfSaleBox);

        showCatalog.setActionCommand(SelectCatalogPointOfSaleListener.SELECTPOINTOFSALE_BTN);
        showCatalog.addActionListener(selectCatalogPointOfSaleListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
