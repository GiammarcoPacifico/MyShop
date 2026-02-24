package View.Panel;

import View.CatalogDecorator.*;

import javax.swing.*;
import java.awt.*;

public class CatalogPanel extends JPanel{
    public CatalogPanel(MainFrame frame, TableForm tableForm) {

        JPanel borderLayoutPanel = new JPanel(new BorderLayout());
        borderLayoutPanel.setBounds(0,0,800, 600);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBounds(borderLayoutPanel.getBounds());

        JPanel buttonFormPanel = new JPanel(new GridBagLayout());

        JLabel infoLabel = new JLabel();

        GridBagConstraints gbc = new GridBagConstraints();

        JTable table;

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        //
        if (tableForm instanceof CustomerTableFormDecorator) {
            gbc.gridy = 0;
            infoLabel = tableForm.getLabels().get("InfoLabel");
            formPanel.add(infoLabel, gbc);
            gbc.gridwidth = 1;
            table = tableForm.getTables().get("CustomerCatalogTable");
            buttonFormPanel.add(tableForm.getButtons().get("AddToTheCartButton"));
        } else if (tableForm instanceof RemoveArticleTableFormDecorator) {
            gbc.gridy = 0;
            infoLabel = tableForm.getLabels().get("InfoLabel");
            formPanel.add(infoLabel, gbc);
            gbc.gridwidth = 1;
            table = tableForm.getTables().get("RemoveArticleTable");
            buttonFormPanel.add(tableForm.getButtons().get("RemoveSelectedButton"));
        }  else if (tableForm instanceof CompositeTableFormDecorator) {
            gbc.gridy = 0;
            infoLabel = tableForm.getLabels().get("InfoLabel");
            formPanel.add(infoLabel, gbc);
            gbc.gridwidth = 1;
            table = tableForm.getTables().get("InsertCompositeTable");
            buttonFormPanel.add(tableForm.getButtons().get("SelectProducts"));
        }  else if (tableForm instanceof ModifyArticleTableFormDecorator) {
            gbc.gridy = 0;
            infoLabel = tableForm.getLabels().get("InfoLabel");
            formPanel.add(infoLabel, gbc);
            gbc.gridwidth = 1;
            table = tableForm.getTables().get("ModifyArticleTable");
        } else if (tableForm instanceof AdminProductTableFormDecorator) {
            gbc.gridy = 0;
            infoLabel = tableForm.getLabels().get("InfoLabel");
            formPanel.add(infoLabel, gbc);
            gbc.gridwidth = 1;
            table = tableForm.getTables().get("AdminProductCatalogTable");
            buttonFormPanel.add(tableForm.getButtons().get("AddToInventory"));
        } else if (tableForm instanceof AdminServiceTableFormDecorator) {
            gbc.gridy = 0;
            infoLabel = tableForm.getLabels().get("InfoLabel");
            table = tableForm.getTables().get("AdminServiceCatalogTable");
            formPanel.add(infoLabel, gbc);
            gbc.gridwidth = 1;
            buttonFormPanel.add(tableForm.getButtons().get("AddToProvide"));
        } else if (tableForm instanceof ManagerCatalogFormDecorator) {
            gbc.gridy = 0;
            infoLabel = tableForm.getLabels().get("InfoLabel");
            formPanel.add(infoLabel, gbc);
            gbc.gridwidth = 1;
            table = tableForm.getTables().get("ManagerCatalogTable");
            buttonFormPanel.add(tableForm.getLabels().get("QuantityLabel"));
            buttonFormPanel.add(tableForm.getFields().get("QuantityField"));
            buttonFormPanel.add(tableForm.getButtons().get("AddQuantityButton"));
        } else {
            infoLabel = new JLabel("<html><h3><b>Check the catalog!</b></h3></html>");
            formPanel.add(infoLabel, gbc);
            gbc.gridwidth = 1;
            table = tableForm.getTables().get("GuestCatalogTable");
        }

        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        formPanel.add(scrollPane, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(5, 0, 0, 5);
        gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(buttonFormPanel, gbc);

        borderLayoutPanel.add(formPanel, BorderLayout.NORTH);

        frame.container.add(borderLayoutPanel);
    }
}
