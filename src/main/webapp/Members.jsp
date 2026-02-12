<%@ page import="java.util.*, model.Register" %>

<html>
<head>
    <title>Member List</title>
</head>
<body>

<h2>Registered Members</h2>

<table border="1">
    <tr>
        <th>User ID</th>
        <th>Password</th>
        <th>Email</th>
        <th>Mobile</th>
    </tr>

<%
    List<Register> members = (List<Register>) request.getAttribute("members");

    if (members != null) {
        for (Register m : members) {
%>
    <tr>
        <td><%= m.getUserId() %></td>
        <td><%= m.getPassword() %></td>
        <td><%= m.getEmail() %></td>
        <td><%= m.getMobile() %></td>
    </tr>
<%
        }
    }
%>

</table>

</body>
</html>
