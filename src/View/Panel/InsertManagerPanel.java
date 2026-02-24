package View.Panel;

import View.Listener.InsertManagerListener;

import javax.swing.*;
import java.awt.*;

public class InsertManagerPanel extends JPanel {

    public InsertManagerPanel(MainFrame frame) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 400, 200);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JLabel infoLabel = new JLabel("<html><h3><b>Fill in with the Manager's info</b><h3></html>");

        JLabel salaryLabel = new JLabel("Salary: ");
        JTextField salaryField = new JTextField(15);

        JComboBox jComboBox = new JComboBox<>();
        jComboBox.setSize(new Dimension(10,5));

        JButton insertManager = new JButton("Confirm");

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
        formPanel.add(salaryLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(salaryField, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(jComboBox, gbc);
        //
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(insertManager, gbc);

        InsertManagerListener managerListener = new InsertManagerListener(frame, salaryField, jComboBox);

        jComboBox.setActionCommand(InsertManagerListener.SELECTUSER_BTN);
        jComboBox.addActionListener(managerListener);

        insertManager.setActionCommand(InsertManagerListener.CONFIRM_BTN);
        insertManager.addActionListener(managerListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
