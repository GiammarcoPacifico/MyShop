package DAO;

import Model.Response;

import java.util.ArrayList;

public interface IResponseDAO {
    Response findById(int id);
    ArrayList<Response> findAll();
    ArrayList<Response> findAllAnswerOfAComment(int idCommento);
}
