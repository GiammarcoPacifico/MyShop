package Model;

import Model.Articles.Article.IArticle;
import Model.Users.Customer;

import java.util.Date;


public class Comment {
    public enum ScoreValue { POOR , MEDIOCRE, GOOD, GREAT, EXCELLENT }
    private int id;
    private String content;
    private Date date;
    private ScoreValue score;
    private IArticle article;
    private Customer customer;

    public Comment() {
        content = "";
        date = null;
        score = null;
        article = null;
        customer = null;
    }

    public Comment(String content, Date date, ScoreValue score, IArticle article, Customer customer) {
        this.content = content;
        this.date = date;
        this.score = score;
        this.article = article;
        this.customer = customer;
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

    public ScoreValue getScore() {
        return score;
    }

    public void setScore(ScoreValue score) {
        this.score = score;
    }

    public IArticle getArticle() {
        return article;
    }

    public void setArticle(IArticle article) {
        this.article = article;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String toStringHtml() {
        return "<p> Comment: "  + content + ", </p><p style=\"color:green\"> &nbsp;" + date + "</p>,<p style=\"color:orange\"> &nbsp;" + score + "</p><p>,&nbsp; " + article.getName() + ";</p><p style=\"color:blue\"> &nbsp;Autore Comment: " + customer.getUsername() + "</p>";
    }

    @Override
    public String toString() {
        return "Comment: "  + content + ", " + date + ", " + score + ", " + article.getName() + "; Autore Comment: " + customer.getUsername();
    }
}
