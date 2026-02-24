package Business;

import DAO.CategoryDAO;
import DAO.ICategoryDAO;
import Model.Articles.Article.Category;

import javax.swing.*;

public class InsertCategoryBusiness {

    String name;

    String type;

    public InsertCategoryBusiness(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public void execute() {
        ICategoryDAO categoryDAO = CategoryDAO.getInstance();
        if(categoryDAO.add(new Category(name, Category.Type.valueOf(type))) == 1){
            JOptionPane.showMessageDialog(null, "Category Insered");
        } else {
            JOptionPane.showMessageDialog(null, "Category Not Insered");
        }
    }

}
