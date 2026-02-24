package DAO;

import Model.Comment;

import java.util.ArrayList;

public interface ICommentDAO {
    Comment findById(int id);
    ArrayList<Comment> findAll();
    int add(Comment comment);
    ArrayList<Comment> findAllByProductId(int id);
}

