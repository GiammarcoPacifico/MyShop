package View.ModifyUserInfoDecorator;

import javax.swing.*;
import java.util.List;

public abstract class CustomModifyUserInfoDecorator extends ModifyUserInfo {

    protected ModifyUserInfo modifyUserInfo;

    @Override
    public abstract List<JLabel> getLabels();

    @Override
    public abstract List<JTextField> getTextFields();

    @Override
    public abstract List<JButton> getButtons();

}
