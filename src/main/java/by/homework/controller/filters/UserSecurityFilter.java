package by.homework.controller.filters;

import by.homework.dto.UserRole;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter(urlPatterns = {"/go/user/*", "/api/message"})
public class UserSecurityFilter extends BaseSecurityFilter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        var user = getCurrentUser(req.getSession(false));

        if (!isUserLoggedIn(user)) {
            redirect(resp, req, "/go/signIn");
            return;
        }

        if (!hasRole(user, UserRole.USER.name()) && !hasRole(user, UserRole.ADMIN.name())) {
            redirect(resp, req, "/go/signIn?error=accessDenied");
            return;
        }

        chain.doFilter(request, response);
    }
}