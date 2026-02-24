package View.HomeDecorator;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public abstract class Menu {

    List<JButton> buttons = new ArrayList<>();

    public List<JButton> getButtons() {
        return buttons;
    }
}
