package View.Panel;

import View.Listener.InsertCategoryListener;

import javax.swing.*;
import java.awt.*;

public class InsertCategoryPanel extends JPanel {
    public InsertCategoryPanel(MainFrame frame) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 400, 200);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel("<html><h3><b>Fill in the field in order to insert a new Category!</b></h3></html>");

        JComboBox typeBox = new JComboBox();

        typeBox.addItem("PRODUCT");
        typeBox.addItem("SERVICE");

        JTextField nameField = new JTextField(15);
        JLabel nameLabel = new JLabel("Name: ");

        JLabel typeLabel = new JLabel("Type: ");

        JButton insertCategoryButton = new JButton("Insert");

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
        formPanel.add(typeLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(typeBox, gbc);
        //
        gbc.gridy = 0;
        gbc.gridx = 0;
        buttonFormPanel.add(insertCategoryButton, gbc);
        //
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonFormPanel, gbc);

        InsertCategoryListener insertCategoryListener = new InsertCategoryListener(frame, nameField, typeBox);

        insertCategoryButton.setActionCommand(InsertCategoryListener.INSERTCATEGORY_BTN);
        insertCategoryButton.addActionListener(insertCategoryListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}