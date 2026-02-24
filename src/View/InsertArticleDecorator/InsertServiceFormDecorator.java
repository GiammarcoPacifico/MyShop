package View.InsertArticleDecorator;

import View.Listener.InsertServiceListener;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;
import java.util.Map;

public class InsertServiceFormDecorator extends CustomInsertArticleFormDecorator {

    private MainFrame frame;

    public InsertServiceFormDecorator(MainFrame frame, InsertArticleForm insertArticleForm) {
        this.frame = frame;
        this.insertArticleForm = insertArticleForm;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.insertArticleForm.labels);

        return labels;
    }

    @Override
    public Map<String, JTextField> getFields() {
        fields.putAll(this.insertArticleForm.fields);

        return fields;
    }

    @Override
    public Map<String, JTextArea> getAreas() {
        areas.putAll(this.insertArticleForm.areas);

        return areas;
    }

    @Override
    public Map<String, JComboBox> getComboBoxes() {
        comboBoxes.putAll(this.insertArticleForm.comboBoxes);

        return comboBoxes;
    }

    @Override
    public Map<String, List<Integer>> getArrayLists() {
        arrayLists.putAll(this.insertArticleForm.arrayLists);

        return arrayLists;
    }

    @Override
    public Map<String, JButton> getButtons() {
        buttons.putAll(this.insertArticleForm.buttons);

        JButton insertService = new JButton("Insert service");



        return buttons;
    }
}
