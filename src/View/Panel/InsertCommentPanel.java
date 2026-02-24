package View.Panel;

import Model.Articles.Product.IProduct;
import Model.Users.Customer;
import View.Listener.InsertCommentListener;

import javax.swing.*;
import java.awt.*;

public class InsertCommentPanel extends JPanel {
    public InsertCommentPanel(MainFrame frame, IProduct product, Customer customer) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0, 0, 500, 400);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel("<html><h3><b>Fill in the field in order to add the comment!</b></h3></html>");

        JLabel contentLabel = new JLabel("Content: ");
        JTextArea contentArea = new JTextArea(9, 30);

        JLabel scoreLabel = new JLabel("Score: ");
        JComboBox scoreBox = new JComboBox<>();

        JButton addCommentButton = new JButton("Add Comment");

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
        formPanel.add(contentLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(contentArea, gbc);
        //
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.LINE_END;
        formPanel.add(scoreLabel, gbc);

        gbc.gridx = 1;
        gbc.insets = new Insets(5, 0, 0, 0);
        gbc.anchor = GridBagConstraints.LINE_START;
        formPanel.add(scoreBox, gbc);
        //
        gbc.gridy = 0;
        gbc.gridx = 0;
        buttonFormPanel.add(addCommentButton);
        //
        gbc.gridy = 3;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonFormPanel, gbc);

        InsertCommentListener insertCommentListener = new InsertCommentListener(frame, product, customer, contentArea, scoreBox);

        addCommentButton.setActionCommand(InsertCommentListener.INSERTCOMMENT_BTN);
        addCommentButton.addActionListener(insertCommentListener);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}

