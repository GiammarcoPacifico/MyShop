package Model;

import Model.Articles.Article.IArticle;
import Model.Users.Manager;

import java.util.Date;

public class Response {
    private int id;
    private String content;
    private Date date;
    private Manager manager;
    private Comment comment;
    private IArticle article;

    public Response() {
        content = "";
        date = null;
        manager = null;
        comment = null;
        article = null;
    }

    public Response(int id, String content, Date date, Manager manager, Comment comment, IArticle article) {
        this.id = id;
        this.content = content;
        this.date = date;
        this.manager = manager;
        this.comment = comment;
            this.article = article;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public Comment getComment() {
        return comment;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }

    public IArticle getArticle() {
        return article;
    }

    public void setArticle(IArticle article) {
        this.article = article;
    }

    public String toStringHtml() {
        return  "<p> Response: " + content + ",</p><p style=\"color:green\"> &nbsp;" + date + "</p>,<p> " + article.getName() + ";</p><p style=\"color:blue\"> &nbsp; Autore Response: " + manager.getUsername() + "</p>";
    }
    @Override
    public String toString() {
        return  "Response: " + content + ", " + date + ", " + article.getName() + "; Autore Response: " + manager.getUsername();
    }
}
