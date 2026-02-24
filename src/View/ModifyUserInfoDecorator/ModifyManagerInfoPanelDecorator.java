package View.ModifyUserInfoDecorator;

import Model.Users.Manager;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class ModifyManagerInfoPanelDecorator extends CustomModifyUserInfoDecorator {

    private MainFrame frame;

    private Manager manager;

    public ModifyManagerInfoPanelDecorator(MainFrame frame, ModifyUserInfo modifyUserInfo, Manager manager) {
        this.frame = frame;
        this.modifyUserInfo = modifyUserInfo;
        this.manager = manager;
    }

    @Override
    public List<JLabel> getLabels() {
        labels.addAll(this.modifyUserInfo.getLabels());

        return labels;
    }

    @Override
    public List<JTextField> getTextFields() {
        textFields.addAll(this.modifyUserInfo.getTextFields());

        return textFields;
    }

    @Override
    public List<JButton> getButtons() {
        buttons.addAll(this.modifyUserInfo.getButtons());

        return buttons;
    }
}
