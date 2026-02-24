package View.Panel;

import View.Listener.InsertPointOfSaleListener;

import javax.swing.*;
import java.awt.*;

public class InsertPointOfSalePanel extends JPanel {

    JComboBox jComboBox;

    public InsertPointOfSalePanel(MainFrame frame){

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 400, 250);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JLabel infoLabel = new JLabel("<html><h3><b>Fill in the field in order to add the Point Of Sale!</b></h3></html>");


        JLabel nameLabel = new JLabel("Name: ");
        JTextField nameField = new JTextField(15);

        JLabel cityLabel = new JLabel("City: ");
        JTextField cityField = new JTextField(15);

        JLabel addressLabel = new JLabel("Address: ");
        JTextField addressField = new JTextField(15);

        JLabel managerLabel = new JLabel("Manager: ");

        JButton insertPointOfSaleButton = new JButton("Confirm");

        jComboBox = new JComboBox();
        jComboBox.setSize(new Dimension(10,5));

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
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(nameLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(nameField, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(cityLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(cityField, gbc);
        //
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(addressLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(addressField, gbc);
        //
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(managerLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(jComboBox, gbc);
        //
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(insertPointOfSaleButton, gbc);

        InsertPointOfSaleListener pointOfSaleListener = new InsertPointOfSaleListener(frame, nameField, cityField, addressField, jComboBox);

        jComboBox.setActionCommand(InsertPointOfSaleListener.SELECTMANAGER_BTN);
        jComboBox.addActionListener(pointOfSaleListener);

        insertPointOfSaleButton.setActionCommand(InsertPointOfSaleListener.CONFIRM_BTN);
        insertPointOfSaleButton.addActionListener(pointOfSaleListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
