package View.CatalogDecorator;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public abstract class TableForm {

    Map<String, JTable> tables = new HashMap<>();

    Map<String, JLabel> labels = new HashMap<>();

    Map<String, JTextField> fields = new HashMap<>();

    Map<String, JButton> buttons = new HashMap<>();

    public Map<String, JTable> getTables() {
        return tables;
    }

    public Map<String, JLabel> getLabels() {
        return labels;
    }

    public Map<String, JTextField> getFields() {
        return fields;
    }

    public Map<String, JButton> getButtons() {
        return buttons;
    }
}
