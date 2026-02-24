package View.ModifyUserInfoDecorator;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public abstract class ModifyUserInfo {
    List<JLabel> labels = new ArrayList<>();

    List<JTextField> textFields = new ArrayList<>();

    List<JButton> buttons = new ArrayList<>();

    public List<JLabel> getLabels() {
        return labels;
    }

    public List<JTextField> getTextFields() {
        return textFields;
    }

    public List<JButton> getButtons() {
        return buttons;
    }

}
