package Business;

import DAO.IUserDAO;
import DAO.UserDAO;
import Model.Users.User;

import java.sql.Date;

public class SignUpBusiness {
    private String name;
    private String surname;
    private String username;
    private String email;
    private String password;
    private String telephone;
    private Date dateOfBirth;
    private String address;
    private String profession;

    public SignUpBusiness(String name, String surname, String username, String email, String password, String telephone, Date dateOfBirth, String address, String profession) {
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

    public void confirm(){
        IUserDAO userDAO = UserDAO.getInstance();
        name = name.substring(0, 1).toUpperCase() + name.substring(1);
        surname = surname.substring(0, 1).toUpperCase() + surname.substring(1);
        username = username.substring(0, 1).toUpperCase() + username.substring(1);
        userDAO.add(new User(name, surname, username, password, email, telephone, dateOfBirth, address, profession));
    }

}

