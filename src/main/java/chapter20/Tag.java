package chapter20;

import java.io.IOException;

import bean.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/chapter20/tag"})
public class Tag extends HttpServlet {

	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		// productビーンを実体化する
		Product p=new Product();
		// productビーンのメンバ変数をセッターで初期化する
		p.setId(1);
		p.setName("まぐろ");
		p.setPrice(100);
		// オブジェクトpをリクエスト属性でフォワード先に渡す
		request.setAttribute("product", p);
		// tag.jspにフォワードする
		request.getRequestDispatcher("tag.jsp")
			.forward(request, response);
	}
}
