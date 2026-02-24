package View.InsertArticleDecorator;

import javax.swing.*;
import java.util.List;
import java.util.Map;

public abstract class CustomInsertArticleFormDecorator extends InsertArticleForm {

    protected InsertArticleForm insertArticleForm;

    @Override
    public abstract Map<String, JLabel> getLabels();

    @Override
    public abstract Map<String, JTextField> getFields();

    @Override
    public abstract Map<String, JTextArea> getAreas();

    @Override
    public abstract Map<String, JComboBox> getComboBoxes();

    @Override
    public abstract Map<String, List<Integer>> getArrayLists();

    @Override
    public abstract Map<String, JButton> getButtons();


}
