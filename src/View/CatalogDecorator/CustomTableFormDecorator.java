package View.CatalogDecorator;

import javax.swing.*;
import java.util.Map;

public abstract class CustomTableFormDecorator extends TableForm {

    protected TableForm tableForm;

    @Override
    public abstract Map<String, JTable> getTables();

    @Override
    public abstract Map<String, JLabel> getLabels();

    @Override
    public abstract Map<String, JTextField> getFields();

    @Override
    public abstract Map<String, JButton> getButtons();
}
