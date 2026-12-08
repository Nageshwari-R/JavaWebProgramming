package app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import service.UserStore;

import java.io.IOException;

/** Handles login form requests and creates authenticated sessions. */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private UserStore userStore;

    @Override
    public void init() {
        userStore = (UserStore) getServletContext().getAttribute(UserStore.class.getName());
    }

    /** Shows the login form. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession(false) != null && request.getSession(false).getAttribute("userEmail") != null) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }

    /** Validates credentials and establishes an authenticated session. */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        UserStore.Account account = userStore.authenticate(email, password);
        if (account == null) {
            request.setAttribute("error", "Invalid email or password.");
            request.setAttribute("email", email);
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }
        establishSession(request, account);
        response.sendRedirect(response.encodeRedirectURL(request.getContextPath() + "/dashboard"));
    }

    static void establishSession(HttpServletRequest request, UserStore.Account account) {
        HttpSession existingSession = request.getSession(false);
        if (existingSession != null) {
            existingSession.invalidate();
        }
        HttpSession session = request.getSession(true);
        session.setAttribute("userName", account.getName());
        session.setAttribute("userEmail", account.getEmail());
    }
}