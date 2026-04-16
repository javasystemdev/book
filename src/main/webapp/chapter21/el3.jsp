<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%-- 三項演算子をELで記述する --%>
${Math.random()<0.5 ? "あたり" : "はずれ"}

<%@include file="../footer.html" %>
