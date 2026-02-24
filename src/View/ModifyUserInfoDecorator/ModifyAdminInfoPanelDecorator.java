package View.ModifyUserInfoDecorator;

import Model.Users.Admin;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class ModifyAdminInfoPanelDecorator extends CustomModifyUserInfoDecorator {

    private MainFrame frame;

    private Admin admin;

    public ModifyAdminInfoPanelDecorator(MainFrame frame, ModifyUserInfo modifyUserInfo, Admin admin) {
        this.frame = frame;
        this.modifyUserInfo = modifyUserInfo;
        this.admin = admin;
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
