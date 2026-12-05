<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    if (session.getAttribute("profile") == null) {
        response.sendRedirect("form.html");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <jsp:useBean id="profile" class="profile.bean.ProfileBean" scope="session" />

    <div class="card">
        <h1>Profile</h1>
        <p><strong>Name:</strong> <jsp:getProperty name="profile" property="name" /></p>
        <p><strong>Student ID:</strong> <jsp:getProperty name="profile" property="studentID" /></p>
        <p><strong>Programme:</strong> <jsp:getProperty name="profile" property="programme" /></p>
        <p><strong>Email:</strong> <jsp:getProperty name="profile" property="email" /></p>
        <p><strong>Hobbies:</strong> <jsp:getProperty name="profile" property="hobbies" /></p>
        <p><strong>Self-Introduction:</strong> <jsp:getProperty name="profile" property="introduction" /></p>

        <a href="form.html">Back to form</a> |
        <a href="ProfileServlet">View All Profiles</a>
    </div>
</body>
</html>