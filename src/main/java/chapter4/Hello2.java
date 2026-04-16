package chapter4;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
// HttpServletクラスをインポートする
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 以下のアノテーションでURLに対応するサーブレットを起動する
// URL:http://localhost:8080/book/chapter3/hello2
@WebServlet(urlPatterns={"/chapter4/hello2"})
// HttpServlet を継承させる
// クラス名の上に記述すること
public class Hello2 extends HttpServlet {
	// 親クラスであるHttpServletがもつdoGet()メソッドをオーバーロード
	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		// このように書くと30行目が日本語が表示できる
		response.setContentType("text/plain; charset=UTF-8");
		
		// レスポンスを出力するストリームを生成
		PrintWriter out=response.getWriter();
		// オブジェクトoutのprintln()メソッドで画面に出力
		out.println("Hello Servlet22222!");
		out.println("こんにちは！");
		// 同じくprintln()メソッドで画面に出力
		out.println(new java.util.Date());
		//英字で自分の名前を出力したスクショを提出
		
	}
}
