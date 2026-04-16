<%-- pageディレクティブで文字エンコーディングを指定 --%>
<%@page contentType="text/html; charset=UTF-8" %>

<p>Hello!</p>
<p>こんにちは！</p>
<%-- htmlのなかにJavaのプログラムを埋め込む --%>
<p><% out.println(new java.util.Date()); %></p>

<!-- htmlのコメントの書き方 -->