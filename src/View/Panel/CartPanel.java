package View.Panel;

import View.CatalogDecorator.TableForm;

import javax.swing.*;
import java.awt.*;

public class CartPanel extends JPanel {

    public CartPanel(MainFrame frame, TableForm tableForm) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 600, 600);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = tableForm.getLabels().get("InfoLabel");

        JTable table = tableForm.getTables().get("CartTable");

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(infoLabel, gbc);
        //
        gbc.gridy = 1;
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        formPanel.add(scrollPane, gbc);
        //
        gbc.gridy = 0;
        gbc.gridx = 0;
        buttonFormPanel.add(tableForm.getButtons().get("AddQuantityButton"), gbc);

        gbc.gridx = 1;
        buttonFormPanel.add(tableForm.getButtons().get("ReduceQuantityButton"), gbc);

        gbc.gridx = 2;
        buttonFormPanel.add(tableForm.getButtons().get("RemoveEntryButton"), gbc);

        gbc.gridx = 3;
        buttonFormPanel.add(tableForm.getButtons().get("ConfirmCartButton"), gbc);
        //
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonFormPanel, gbc);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}

