package app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.UserStore;
import java.io.IOException;
@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {
    private UserStore userStore;
@Override
    public void init() {
        userStore = (UserStore) getServletContext().getAttribute(UserStore.class.getName());
    }
 @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (request.getSession(false) != null && request.getSession(false).getAttribute("userEmail") != null) {
            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(request, response);
    }

    /** Validates registration input, saves the account, and logs the new user in. */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        if (password == null || !password.equals(confirmPassword)) {
            showError(request, response, "Passwords do not match.", name, email);
            return;
        }

        try {
            UserStore.Account account = userStore.register(name, email, password);
            LoginServlet.establishSession(request, account);
            response.sendRedirect(response.encodeRedirectURL(request.getContextPath() + "/dashboard"));
        } catch (IllegalArgumentException exception) {
            showError(request, response, exception.getMessage(), name, email);
        }
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, String message,
                           String name, String email) throws ServletException, IOException {
        request.setAttribute("error", message);
        request.setAttribute("name", name);
        request.setAttribute("email", email);
        request.getRequestDispatcher("/WEB-INF/views/signup.jsp").forward(request, response);
    }
}