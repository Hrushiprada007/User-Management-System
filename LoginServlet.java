package in.hrushiit.servlet;

import java.io.IOException;

import in.hrushiit.dao.UserDAO;
import in.hrushiit.dao.UserDAOImpl;
import in.hrushiit.dto.UserDTO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // 1. Read form data
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // 2. Call DAO
        UserDAO dao = new UserDAOImpl();
        UserDTO user = dao.loginUser(email, password);

        // 3. Login success
        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            res.sendRedirect("welcome.html");
        }
        // 4. Login failure
        else {
            res.setContentType("text/html");
            res.getWriter().println("<h3 style='color:red'>Invalid Email or Password</h3>");
            res.getWriter().println("<a href='login.html'>Try Again</a>");
        }
    }
}
