package chapter6;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Page;

@WebServlet(urlPatterns={"/chapter6/select"})
public class Select extends HttpServlet {

	public void doPost (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		// html のページを日本語に対応させる
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter out=response.getWriter();

		// リクエストパラメータを日本語に対応させる
		request.setCharacterEncoding("UTF-8");
		// リクエストパラメータの中身をそれぞれ変数に代入
		String count=request.getParameter("count");
		String payment=request.getParameter("payment");
		String review=request.getParameter("review");
		String mail=request.getParameter("mail");

		Page.header(out);
		out.println("<p>"+count+"個の商品をカートに入れました。</p>");
		out.println("<p>お支払い方法を"+payment+"に設定しました。</p>");
		out.println("<p>ご感想ありがとうございます。</p>");
		out.println("<p>「"+review+"」</p>");
		if (mail!=null) {
			out.println("<p>メールをお送りします。</p>");
		} else {
			out.println("<p>メールはお送りしません。</p>");
		}
		Page.footer(out);
	}
}
