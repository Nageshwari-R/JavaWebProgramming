package app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** Restricts dashboard access to users with an authenticated HTTP session. */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    /** Forwards authenticated users to the dashboard JSP. */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        if (request.getSession(false) == null || request.getSession(false).getAttribute("userEmail") == null) {
            response.sendRedirect(request.getContextPath() + "/login?required=1");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
    }
}