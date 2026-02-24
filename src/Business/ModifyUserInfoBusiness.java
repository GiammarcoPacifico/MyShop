package Business;

import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Users.User;

import java.sql.Date;


public class ModifyUserInfoBusiness {

    private User user;
    private String name;
    private String surname;
    private String username;
    private String email;
    private String password;
    private String telephone;
    private Date dateOfBirth;
    private String address;
    private String profession;

    public ModifyUserInfoBusiness(User user, String name, String surname, String username, String email, String password, String telephone, Date dateOfBirth, String address, String profession) {
        this.user = user;
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.email = email;
        this.password = password;
        this.telephone = telephone;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.profession = profession;
    }

    public void execute() {
        IUserDAO userDAO = UserDAO.getInstance();
        userDAO.update(user, name, surname, username, email, password, telephone, dateOfBirth, address, profession);
    }


}
