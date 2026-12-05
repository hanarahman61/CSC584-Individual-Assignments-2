# CSC584-Individual-Assignment-2

**Name:** NURHANA SYAFIAH BINTI MOHD ABDUL RAHMAN
**Student ID:** 2026112989

## Project Description
Enhancement of Profile Management System that stores and manages student profiles in a database.
Users can add, view, search, edit and delete profiles. The application is built with
HTML forms, Java Servlet, JavaBean, JDBC and JSP, and follows the MVC concept.

| Component | Role | Files |
|-----------|------|-------|
| Model | JavaBean | `ProfileBean.java` |
| View | JSP / HTML pages | `index.jsp`, `form.html`, `profile.jsp`, `viewProfiles.jsp`, `editProfile.jsp` |
| Controller | Servlet | `ProfileServlet.java` |

## Implemented Features
- Add a new profile using an HTML form (saved to the database with JDBC)
- Display the saved profile after submission (`profile.jsp`)
- View all profiles in a table (`viewProfiles.jsp`)
- Can Search Profile by Name or Student ID
- The profile can be edited (`editProfile.jsp`)
- The data can also be deleted
- Duplicate Student ID is detected and a message is shown
- Consistent CSS styling across all pages

## Technologies
- NetBeans IDE, GlassFish Server 4.1.1
- Java 8, Servlet, JSP, JavaBean, JDBC
- HTML5, CSS

## Database
- Database name: `StudentProfilesDB` (user `app`, password `app`)
- Table: `Profile` (studentID, name, programme, email, hobbies, introduction)
- database.sql


## How to Run
1. In NetBeans, start the server: Services > Databases > Java DB > Start Server.
2. Create the database `StudentProfilesDB` with user `app` and password `app` following database.sql.
3. Connect to it and run. 
4. Open the `PersonalProfile` project in NetBeans, then Clean and Build.
5. Run the project and open `http://localhost:8080/PersonalProfile/`
/delete.png)

## Screenshots
[Screenshots of Profile Management System.pdf](https://github.com/user-attachments/files/35906039/Screenshots.of.Profile.Management.System.pdf)

