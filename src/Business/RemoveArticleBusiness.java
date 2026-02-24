package Business;

import DAO.ArticleDAO;
import DAO.IArticleDAO;
import DAO.IInventoryDAO;
import DAO.InventoryDAO;
import Model.Articles.Article.IArticle;

public class RemoveArticleBusiness {

    private int idArticle;

    public RemoveArticleBusiness(int idArticle) {
        this.idArticle = idArticle;
    }

    public void execute() {
        IArticleDAO articleDAO = ArticleDAO.getInstance();
        IArticle article = articleDAO.findById(idArticle);

        if (articleDAO.isService(article.getName())) {
            articleDAO.removeServiceById(article.getIdArticle());
        } else if (articleDAO.isProduct(article.getName())){
            IInventoryDAO inventoryDAO = InventoryDAO.getInstance();
            inventoryDAO.removeByIdProduct(article.getIdArticle());
            articleDAO.removeProductById(article.getIdArticle());
        }

        articleDAO.removeById(idArticle);
    }
}
