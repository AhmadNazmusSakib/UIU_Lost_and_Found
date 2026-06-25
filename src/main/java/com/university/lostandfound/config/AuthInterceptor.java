package com.university.lostandfound.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Auth Interceptor — protects admin-only routes.
 *
 * If someone tries to access /admin/** or POST /delete/**
 * without being logged in as admin → redirect to /login
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        String path = request.getServletPath();
        HttpSession session = request.getSession(false);
        boolean isAdmin = (session != null && Boolean.TRUE.equals(session.getAttribute("isAdmin")));
        boolean isUser = (session != null && Boolean.TRUE.equals(session.getAttribute("isUser")));

        // Allow admin login page without authentication
        // Allow public pages (login, register, home, static assets)
        if (path.equals("/login") || path.equals("/admin-login") || path.equals("/register") || path.equals("/")) {
            return true;
        }

        // Admin routes require admin role
        if (path.startsWith("/admin")) {
            if (!isAdmin) {
                response.sendRedirect(request.getContextPath() + "/login?error=unauthorized");
                return false;
            }
            return true;
        }

        // Protected user/admin actions (dashboard, add, delete)
        if (path.startsWith("/dashboard") || path.startsWith("/add") || path.startsWith("/delete")) {
            if (!isAdmin && !isUser) {
                response.sendRedirect(request.getContextPath() + "/login?error=unauthorized");
                return false;
            }
            return true;
        }

        // All other paths are public
        return true;
    }
}
