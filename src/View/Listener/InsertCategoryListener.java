package View.Listener;

import Business.InsertCategoryBusiness;
import DAO.CategoryDAO;
import DAO.ICategoryDAO;
import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Articles.Article.Category;
import Model.Users.Manager;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InsertCategoryListener implements ActionListener {
    private MainFrame frame;
    private JTextField name;
    private JComboBox typeBox;
    public final static String INSERTCATEGORY_BTN = "insertcategory_btn";
    public InsertCategoryListener(MainFrame frame, JTextField name, JComboBox typeBox){
        this.frame = frame;
        this.name = name;
        this.typeBox = typeBox;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (INSERTCATEGORY_BTN.equals(action)){
            String name = this.name.getText();
            String type = (String) typeBox.getSelectedItem();

            InsertCategoryBusiness insertCategoryBusiness = new InsertCategoryBusiness(name, type);
            insertCategoryBusiness.execute();
        }
    }

}
