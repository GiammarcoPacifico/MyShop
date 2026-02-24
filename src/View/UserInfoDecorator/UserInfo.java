package View.UserInfoDecorator;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public abstract class UserInfo {

    List<JLabel> infos = new ArrayList<>();

    List<JButton> buttons = new ArrayList<>();

    public List<JLabel> getInfos() {
        return infos;
    }

    public List<JButton> getButtons() {
        return buttons;
    }

}
