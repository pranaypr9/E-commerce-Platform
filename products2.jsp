<%@ page import="java.util.*" %>
<%@ page import="product" %>

<%
List<product> list = (List<product>) request.getAttribute("products");
for(product p : list){
%>
