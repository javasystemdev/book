<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>

<%@page import="java.util.List, java.util.ArrayList" %>
<%@page import="java.util.Map, java.util.HashMap" %>
<%-- スクリプトレット --%>
<%
// 配列 --
int[] array={0, 1, 2};
request.setAttribute("array", array); // ページ属性で共有
// リスト
List<String> list=new ArrayList<>();
list.add("zero");
list.add("one");
list.add("two");
request.setAttribute("list", list);
// 辞書
Map<String, String> map=new HashMap<>();
map.put("zero", "零");
map.put("one", "壱");
map.put("two", "弐");
request.setAttribute("map", map);
%>

${array[1]}<br> <%-- 1が出力される --%>
${list[2]}<br> <%-- two --%>
${map["one"]}<br> <%-- 壱 --%>
${map.two} <%-- 弐 --%>

<%@include file="../footer.html" %>
