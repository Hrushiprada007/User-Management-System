package in.hrushiit.servlet;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import in.hrushiit.dto.UserDTO;
import in.hrushiit.dao.UserDAO;
import in.hrushiit.dao.UserDAOImpl;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String fname = req.getParameter("fname");
        String lname = req.getParameter("lname");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String gender = req.getParameter("gender");

        // 🔥 DEBUG LINE (TEMPORARY)
        System.out.println("FNAME=" + fname);
        System.out.println("LNAME=" + lname);

        UserDTO user = new UserDTO();
        user.setFname(fname);
        user.setLname(lname);
        user.setEmail(email);
        user.setPassword(password);
        user.setGender(gender);

        UserDAO dao = new UserDAOImpl();
        boolean status = dao.registerUser(user);

        if (status) {
            res.sendRedirect("login.html");
        } else {
            res.getWriter().println("Registration Failed");
        }
    }
}
