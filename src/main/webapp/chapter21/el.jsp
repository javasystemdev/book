<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>

<%-- <p>${requestScope.product.id}：${requestScope.product.name}：${requestScope.product.price}</p>--%>
<p>${product["id"]}：${requestScope.product.name}：${requestScope.product.price}</p>

<%@include file="../footer.html" %>
