package View.Panel;

import View.Listener.InsertSupplierListener;

import javax.swing.*;
import java.awt.*;

public class InsertSupplierPanel extends JPanel {
    public InsertSupplierPanel(MainFrame frame) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 400, 250);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        GridBagConstraints gbc = new GridBagConstraints();

        JLabel infoLabel = new JLabel("<html><h3><b>Fill in the fields in order to insert the supplier!</b></h3></html>");

        JTextField nameField = new JTextField(15);
        JLabel nameLabel = new JLabel("Name: ");

        JTextField webField = new JTextField(15);
        JLabel webLabel = new JLabel("Web: ");

        JTextField cityField = new JTextField(15);
        JLabel cityLabel = new JLabel("City: ");

        JTextField addressField = new JTextField(15);
        JLabel addressLabel = new JLabel("Address: ");

        JButton insertSupplier = new JButton("Confirm ");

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
        formPanel.add(webLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(webField, gbc);
        //
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(cityLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(cityField, gbc);
        //
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(addressLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(addressField, gbc);
        //
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(insertSupplier, gbc);

        InsertSupplierListener supplierListener = new InsertSupplierListener(frame, nameField, webField, cityField, addressField);

        insertSupplier.setActionCommand(InsertSupplierListener.INSERTSUPPLIER_BTN);
        insertSupplier.addActionListener(supplierListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
