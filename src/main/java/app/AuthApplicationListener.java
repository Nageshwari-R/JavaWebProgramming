package app;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import service.UserStore;

import java.io.IOException;

/** Initializes the shared account store when the web application starts. */
@WebListener
public class AuthApplicationListener implements ServletContextListener {
    /** Loads persisted accounts into the application context. */
    @Override
    public void contextInitialized(ServletContextEvent event) {
        try {
            event.getServletContext().setAttribute(UserStore.class.getName(), new UserStore(event.getServletContext()));
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to initialize travel user accounts.", exception);
        }
    }
}