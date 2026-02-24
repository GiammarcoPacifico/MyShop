package View.ModifyUserInfoDecorator;

import Model.Users.Customer;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class ModifyCustomerInfoPanelDecorator extends CustomModifyUserInfoDecorator {

    private MainFrame frame;

    private Customer customer;
    public ModifyCustomerInfoPanelDecorator(MainFrame frame, ModifyUserInfo modifyUserInfo, Customer customer) {
        this.frame = frame;
        this.modifyUserInfo = modifyUserInfo;
        this.customer = customer;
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
