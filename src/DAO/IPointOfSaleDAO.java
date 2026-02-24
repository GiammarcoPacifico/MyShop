package DAO;

import Model.Articles.Article.IArticle;
import Model.Articles.Service.Service;
import Model.PointOfSale.PointOfSale;
import Model.Users.Customer;
import Model.Users.User;

import java.util.ArrayList;

public interface IPointOfSaleDAO {
    PointOfSale findById(int id);
    PointOfSale findByName(String name);
    ArrayList<PointOfSale> findAll();
    int add(PointOfSale pointOfSale);
    PointOfSale findByManagerId(int idManager);
    ArrayList<PointOfSale> findAllNotSubscribedPointOfSale(User user);
    ArrayList<PointOfSale> findAllSubscribedPointOfSale(User user);
    int addService(PointOfSale pointOfSale, IArticle service);

}