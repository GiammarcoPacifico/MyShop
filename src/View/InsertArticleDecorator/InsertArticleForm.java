package View.InsertArticleDecorator;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class InsertArticleForm {

    Map<String, JTable> tables = new HashMap<>();

    Map<String, JLabel> labels = new HashMap<>();

    Map<String, JTextField> fields = new HashMap<>();

    Map<String, JTextArea> areas = new HashMap<>();

    Map<String, JComboBox> comboBoxes = new HashMap<>();

    Map<String, JButton> buttons = new HashMap<>();

    Map<String, List<Integer>> arrayLists = new HashMap<>();

    public Map<String, JTable> getTables() {
        return tables;
    }

    public Map<String, JLabel> getLabels() {
        return labels;
    }

    public Map<String, JTextField> getFields() {
        return fields;
    }

    public Map<String, JTextArea> getAreas() {
        return areas;
    }

    public Map<String, JComboBox> getComboBoxes() {
        return comboBoxes;
    }

    public Map<String, List<Integer>> getArrayLists() {
        return arrayLists;
    }

    public Map<String, JButton> getButtons() {
        return buttons;
    }

}