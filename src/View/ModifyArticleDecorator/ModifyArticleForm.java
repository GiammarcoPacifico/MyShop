package View.ModifyArticleDecorator;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public abstract class ModifyArticleForm {

    Map<String, JLabel> labels = new HashMap<>();

    Map<String, JTextField> fields = new HashMap<>();

    Map<String, JTextArea> areas = new HashMap<>();

    Map<String, JComboBox> comboBoxes = new HashMap<>();

    Map<String, JButton> buttons = new HashMap<>();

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

    public Map<String, JButton> getButtons() {
        return buttons;
    }

}