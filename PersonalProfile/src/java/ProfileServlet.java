package profile;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import profile.bean.ProfileBean;

@WebServlet({"/ProfileServlet", "/viewProfiles"})
public class ProfileServlet extends HttpServlet {

    private static final String URL = "jdbc:derby://localhost:1527/StudentProfilesDB";
    private static final String USER = "app";
    private static final String PASSWORD = "app";

    //  add a new profile 
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // create qnd fill it with form data
        ProfileBean profile = new ProfileBean();
        profile.setStudentID(request.getParameter("studentID"));
        profile.setName(request.getParameter("name"));
        profile.setProgramme(request.getParameter("programme"));
        profile.setEmail(request.getParameter("email"));
        profile.setHobbies(request.getParameter("hobbies"));
        profile.setIntroduction(request.getParameter("introduction"));

        // update
        if (request.getParameter("update") != null) {
            updateProfile(profile, response);
            return;
        }
        
        // delete
        if (request.getParameter("delete") != null) {
            deleteProfile(request.getParameter("studentID"), response);
            return;
        }

        try {
            // JDBc
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, profile.getStudentID());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntroduction());
            ps.executeUpdate();

            ps.close();
            con.close();

            // send the bean to the JSP
            HttpSession session = request.getSession();
            session.setAttribute("profile", profile);
            response.sendRedirect("profile.jsp");
        } catch (SQLException e) {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            if ("23505".equals(e.getSQLState())) {   // duplicate primary key
                out.println("<p>Student ID already exists. Please use a different ID.</p>");
            } else {
                out.println("Database error: " + e.getMessage());
            }
            out.println("<a href='form.html'>Back to form</a>");
        } catch (Exception e) {
            PrintWriter out = response.getWriter();
            out.println("Error: " + e.getMessage());
        }
    }

    // save the edited profile, then go back to the list
    private void updateProfile(ProfileBean profile, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "UPDATE Profile SET name=?, programme=?, email=?, hobbies=?, introduction=? "
                       + "WHERE studentID=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, profile.getName());
            ps.setString(2, profile.getProgramme());
            ps.setString(3, profile.getEmail());
            ps.setString(4, profile.getHobbies());
            ps.setString(5, profile.getIntroduction());
            ps.setString(6, profile.getStudentID());
            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            if (rows == 0) {
                response.getWriter().println("Update failed: no record found with that Student ID.");
                return;
            }
            response.sendRedirect("ProfileServlet");

        } catch (Exception e) {
            response.getWriter().println("Update failed: " + e.getMessage());
        }
    }

    // delete a profile, then go back to the list
private void deleteProfile(String studentID, HttpServletResponse response)
        throws IOException {

    response.setContentType("text/html;charset=UTF-8");

    try {
        Class.forName("org.apache.derby.jdbc.ClientDriver");
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

        PreparedStatement ps = con.prepareStatement("DELETE FROM Profile WHERE studentID = ?");
        ps.setString(1, studentID);
        ps.executeUpdate();

        ps.close();
        con.close();

        response.sendRedirect("ProfileServlet");

    } catch (Exception e) {
        response.getWriter().println("Delete failed: " + e.getMessage());
    }
}
    // retrieve profiles b3
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String searchBy = request.getParameter("searchBy");
        String keyword = request.getParameter("keyword");

        ArrayList<ProfileBean> profileList = new ArrayList<ProfileBean>();

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            PreparedStatement ps;
            if (keyword != null && !keyword.trim().isEmpty()) {
                // search by student ID or name
                String sql;
                if ("studentID".equals(searchBy)) {
                    sql = "SELECT * FROM Profile WHERE UPPER(studentID) LIKE ?";
                } else {
                    sql = "SELECT * FROM Profile WHERE UPPER(name) LIKE ?";
                }
                ps = con.prepareStatement(sql);
                ps.setString(1, "%" + keyword.trim().toUpperCase() + "%");
            } else {
                // jst show all profiles
                ps = con.prepareStatement("SELECT * FROM Profile");
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ProfileBean p = new ProfileBean();
                p.setStudentID(rs.getString("studentID"));
                p.setName(rs.getString("name"));
                p.setProgramme(rs.getString("programme"));
                p.setEmail(rs.getString("email"));
                p.setHobbies(rs.getString("hobbies"));
                p.setIntroduction(rs.getString("introduction"));
                profileList.add(p);
            }

            rs.close();
            ps.close();
            con.close();

           HttpSession session = request.getSession();
           session.setAttribute("profileList", profileList);
           response.sendRedirect("viewProfiles.jsp");
        } 
        catch (Exception e) {
            PrintWriter out = response.getWriter();
            out.println("Error: " + e.getMessage());
        }
    }
}