<%-- 
    Document   : editProfile
    Author     : hana
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%
    String studentID = request.getParameter("studentID");
    String name = "", programme = "", email = "", hobbies = "", introduction = "";
    String error = null;

    Connection conn = null;
    PreparedStatement stmt = null;
    ResultSet rs = null;
    try {
        Class.forName("org.apache.derby.jdbc.ClientDriver");
        conn = DriverManager.getConnection("jdbc:derby://localhost:1527/StudentProfilesDB", "app", "app");
        stmt = conn.prepareStatement("SELECT * FROM Profile WHERE studentID = ?");
        stmt.setString(1, studentID);
        rs = stmt.executeQuery();
        if (rs.next()) {
            name = rs.getString("name");
            programme = rs.getString("programme");
            email = rs.getString("email");
            hobbies = rs.getString("hobbies");
            introduction = rs.getString("introduction");
        } else {
            error = "No profile found with that Student ID.";
        }
    } catch (SQLException e) {
        error = "Error retrieving profile: " + e.getMessage();
    } finally {
        if (rs != null) rs.close();
        if (stmt != null) stmt.close();
        if (conn != null) conn.close();
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="card">
        <h1>Edit Profile</h1>
        <% if (error != null) { %>
            <p style="color:red"><%= error %></p>
        <% } else { %>
        <%-- sends data to editProfile --%>
        <form action="ProfileServlet" method="post">
            <input type="hidden" name="studentID" value="<%= studentID %>">

            <label>Name</label>
            <input type="text" name="name" maxlength="100" value="<%= name %>" required>

            <label>Programme</label>
            <input type="text" name="programme" maxlength="100" value="<%= programme %>" required>

            <label>Email</label>
            <input type="email" name="email" maxlength="100" value="<%= email %>" required>

            <label>Hobbies</label>
            <input type="text" name="hobbies" maxlength="255" value="<%= hobbies %>" required>

            <label>Short Self-Introduction</label>
            <textarea name="introduction" rows="4" maxlength="500" required><%= introduction %></textarea>

           <button type="submit" name="update">Update Profile</button>
        </form>
        <% } %>
        <a href="ProfileServlet">Back to Profile List</a>
    </div>
</body>
</html>