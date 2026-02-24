package View.UserInfoDecorator;

import Model.Users.Admin;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class AdminInfoPanelDecorator extends CustomUserInfoDecorator {

    private MainFrame frame;

    private Admin admin;

    public AdminInfoPanelDecorator(MainFrame frame, UserInfo userInfo, Admin admin) {
        this.frame = frame;
        this.userInfo = userInfo;
        this.admin = admin;
    }

    @Override
    public List<JLabel> getInfos() {
        infos.addAll(this.userInfo.getInfos());

        return infos;
    }

    @Override
    public List<JButton> getButtons() {
        buttons.addAll(this.userInfo.getButtons());

        return buttons;
    }
}
