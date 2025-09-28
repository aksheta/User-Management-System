<%@ page import="java.util.List" %>
<%@ page import="org.ad.entity.User" %>
<jsp:include page="include/header.jsp"/>

<h3>List Users</h3>
<table border= "1">
<thead>
<th> User</th>
<th> Username</th>
<th>Email</th>
</thead>
<%
List<User> Listusers = (List)request.getAttribute("listusers");
for (User _user: Listusers){
	out.print("<tr>");
	out.print("<td>"+ _user.getUsers_id()+"</td>");
	out.print("<td>"+ _user.getUsername()+"</td>");
	out.print("<td>"+ _user.getEmail()+"</td>");
	out.print("</tr>");
}
%>
</table>
<jsp:include page="include/footer.jsp"/>