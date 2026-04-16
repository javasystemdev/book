<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%-- addメソッドを宣言で定義する --%>
<%!
int add(int a, int b) {
	return a+b;
}
%>

<p>1+2=<%=add(1, 2) %></p>
<p>3+4=<%=add(3, 4) %></p>

<%@include file="../footer.html" %>

<%-- <%= は式をあらわす（式の結果を画面に表示する） --%>
<%-- <%! は宣言をあらわす（変数やメソッドを定義する） --%>
