package chapter16;
import java.io.IOException;

// beanパッケージのProductクラスをインポートする
import bean.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
// webアノテーションの定義
@WebServlet(urlPatterns={"/chapter16/attribute"})
public class Attribute extends HttpServlet {

	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		// Productクラスを実体化する
		Product p=new Product();
		// セッターを使って属性を初期化する
		p.setId(1);
		p.setName("まぐろ");
		p.setPrice(100);
		// setAttributeメソッド でリクエスト属性に
		// オブジェクトp をセットする
		request.setAttribute("product", p);
		// attribute.jspにフォワードする
		request.getRequestDispatcher("attribute.jsp")
			.forward(request, response);
	}
}
