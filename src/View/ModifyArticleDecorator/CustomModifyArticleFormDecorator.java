package View.ModifyArticleDecorator;

import View.InsertArticleDecorator.InsertArticleForm;

import javax.swing.*;
import java.util.Map;

public abstract class CustomModifyArticleFormDecorator extends ModifyArticleForm {

    protected ModifyArticleForm modifyArticleForm;

    @Override
    public abstract Map<String, JLabel> getLabels();

    @Override
    public abstract Map<String, JTextField> getFields();

    @Override
    public abstract Map<String, JTextArea> getAreas();

    @Override
    public abstract Map<String, JComboBox> getComboBoxes();

    @Override
    public abstract Map<String, JButton> getButtons();


}
