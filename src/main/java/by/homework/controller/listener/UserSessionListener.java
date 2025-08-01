package by.homework.controller.listener;

import by.homework.dto.User;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@WebListener
public class UserSessionListener implements HttpSessionListener, ServletContextListener {

    private static final Set<String> onlineUsers = Collections.synchronizedSet(new HashSet<>());

    public static void add(String login) {
        if (login != null && !login.trim().isEmpty()) {
            onlineUsers.add(login);
            System.out.printf("[UserSessionListener] User logged in: %s | Online: %d%n", login, onlineUsers.size());
        }
    }

    public static void remove(String login) {
        if (login != null && !login.trim().isEmpty()) {
            onlineUsers.remove(login);
            System.out.printf("[UserSessionListener] User logged out: %s | Online: %d%n", login, onlineUsers.size());
        }
    }

    public static List<String> getOnlineUsers() {
        synchronized (onlineUsers) {
            return List.copyOf(onlineUsers);
        }
    }

    public List<String> getOnlineUsersInstance() {
        return getOnlineUsers();
    }

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        System.out.printf("[UserSessionListener] Session created: %s%n", se.getSession().getId());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        HttpSession session = se.getSession();
        Object currentUser = session.getAttribute("currentUser");

        if (currentUser instanceof User user) {
            remove(user.getLogin());
            System.out.printf("[UserSessionListener] Session ended: %s | User: %s%n", session.getId(), user.getLogin());
        } else {
            System.out.printf("[UserSessionListener] Session ended: %s | No user found in session.%n", session.getId());
        }
    }

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        ServletContext context = sce.getServletContext();
        context.setAttribute("userTracker", this);
        System.out.println("[UserSessionListener] Listener initialized and registered in ServletContext.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        onlineUsers.clear();
        System.out.println("[UserSessionListener] Context destroyed. Online user list cleared.");
    }
}
