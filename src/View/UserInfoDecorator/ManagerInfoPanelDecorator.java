package View.UserInfoDecorator;

import Model.Users.Manager;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class ManagerInfoPanelDecorator extends CustomUserInfoDecorator {
    private MainFrame frame;
    private Manager manager;
    public ManagerInfoPanelDecorator(MainFrame frame, UserInfo userInfo, Manager manager) {
        this.frame = frame;
        this.userInfo = userInfo;
        this.manager = manager;
    }

    @Override
    public List<JLabel> getInfos() {
        infos.addAll(this.userInfo.getInfos());

        JLabel salaryLabel = new JLabel("Salary: " + manager.getSalary());
        infos.add(salaryLabel);

        return infos;
    }

    @Override
    public List<JButton> getButtons() {
        buttons.addAll(this.userInfo.getButtons());

        return buttons;
    }
}
