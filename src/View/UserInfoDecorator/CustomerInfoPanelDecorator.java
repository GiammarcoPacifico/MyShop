package View.UserInfoDecorator;

import Model.Users.Customer;
import View.Panel.MainFrame;

import javax.swing.*;
import java.util.List;

public class CustomerInfoPanelDecorator extends CustomUserInfoDecorator {

    private MainFrame frame;

    private Customer customer;

    public CustomerInfoPanelDecorator(MainFrame frame, UserInfo userInfo, Customer customer) {
        this.frame = frame;
        this.userInfo = userInfo;
        this.customer = customer;
    }

    @Override
    public List<JLabel> getInfos() {
        infos.addAll(this.userInfo.getInfos());

        JLabel favoriteChannel = new JLabel("Favorite Channel: " + customer.getFavoriteChannel());
        infos.add(favoriteChannel);

        return infos;
    }

    @Override
    public List<JButton> getButtons() {
        buttons.addAll(this.userInfo.getButtons());

        return buttons;
    }
}
