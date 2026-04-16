package chapter23;

import java.util.List;

import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;

public class SearchAction extends Action {
	public String execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {
		// keywordを取得
		String keyword=request.getParameter("keyword");
		// 製品DAOに接続する
		ProductDAO dao=new ProductDAO();
		// リスト形式でデータを取得
		List<Product> list=dao.search(keyword);

		request.setAttribute("list", list);

		return "list.jsp";
	}
}
