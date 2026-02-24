package View.ModifyArticleDecorator;

import View.InsertArticleDecorator.CustomInsertArticleFormDecorator;
import View.InsertArticleDecorator.InsertArticleForm;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.Map;

public class ModifyProductFormDecorator extends CustomModifyArticleFormDecorator {

    private MainFrame frame;

    public ModifyProductFormDecorator(MainFrame frame, ModifyArticleForm modifyArticleForm) {
        this.frame = frame;
        this.modifyArticleForm = modifyArticleForm;
    }

    @Override
    public Map<String, JLabel> getLabels() {
        labels.putAll(this.modifyArticleForm.labels);

        return labels;
    }

    @Override
    public Map<String, JTextField> getFields() {
        fields.putAll(this.modifyArticleForm.fields);

        return fields;
    }

    @Override
    public Map<String, JTextArea> getAreas() {
        areas.putAll(this.modifyArticleForm.areas);

        return areas;
    }

    @Override
    public Map<String, JComboBox> getComboBoxes() {
        comboBoxes.putAll(this.modifyArticleForm.comboBoxes);

        return comboBoxes;
    }

    @Override
    public Map<String, JButton> getButtons() {
        buttons.putAll(this.modifyArticleForm.buttons);

        return buttons;
    }
}
