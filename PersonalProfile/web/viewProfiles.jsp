<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="profile.bean.ProfileBean"%>
<%
    ArrayList<ProfileBean> profileList = (ArrayList<ProfileBean>) session.getAttribute("profileList");
    if (profileList == null) {
        response.sendRedirect("ProfileServlet");
        return;
    }
    session.removeAttribute("profileList");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All student profiles</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="card wide">
        <h1>Student Profiles</h1>

        <!-- Search -->
        <form action="ProfileServlet" method="get" class="search">
            <select name="searchBy">
                <option value="name">Name</option>
                <option value="studentID">Student ID</option>
            </select>
            <input type="text" name="keyword" placeholder="Search...">
            <button type="submit">Search</button>
        </form>
        
        <table>
            <tr>
                <th>No.</th>
                <th>Student ID</th>
                <th>Name</th>
                <th>Programme</th>
                <th>Email</th>
                <th>Hobbies</th>
                <th>Introduction</th>
                <th>Action</th>
            </tr>
            <%
                int no = 1;
                for (ProfileBean p : profileList) {
            %>
            <tr>
                <td><%= no++ %></td>
                <td><%= p.getStudentID() %></td>
                <td><%= p.getName() %></td>
                <td><%= p.getProgramme() %></td>
                <td><%= p.getEmail() %></td>
                <td><%= p.getHobbies() %></td>
                <td><%= p.getIntroduction() %></td>
                <td class="actions">
                    <a href="editProfile.jsp?studentID=<%= p.getStudentID() %>">Edit</a>
                    <form action="ProfileServlet" method="post">
                        <input type="hidden" name="studentID" value="<%= p.getStudentID() %>">
                        <button type="submit" name="delete">Delete</button>
                    </form>
                </td>
            </tr>
            <%
                }
                if (profileList.isEmpty()) {
            %>
            <tr><td colspan="8" style="text-align:center;">No profiles found.</td></tr>
            <%
                }
            %>
        </table>
        

        <a href="form.html">Add New Profile</a> |
        <a href="ProfileServlet">Show All</a>
    </div>
</body>
</html>