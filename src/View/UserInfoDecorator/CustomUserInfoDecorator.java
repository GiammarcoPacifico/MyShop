package View.UserInfoDecorator;

import javax.swing.*;
import java.util.List;

public abstract class CustomUserInfoDecorator extends UserInfo {

    protected UserInfo userInfo;

    @Override
    public abstract List<JLabel> getInfos();

    @Override
    public abstract List<JButton> getButtons();
}
