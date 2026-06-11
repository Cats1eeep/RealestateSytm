package com.realestate.utils;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * 用户上下文工具类
 */
public class UserContext {

    public static Long getCurrentUserId() {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return null;
        }
        Object userId = request.getSession().getAttribute("userId");
        return userId != null ? (Long) userId : null;
    }

    public static String getCurrentUsername() {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return null;
        }
        Object username = request.getSession().getAttribute("username");
        return username != null ? (String) username : null;
    }

    public static Integer getCurrentRole() {
        HttpServletRequest request = getRequest();
        if (request == null) {
            return null;
        }
        Object role = request.getSession().getAttribute("role");
        return role != null ? (Integer) role : null;
    }

    public static boolean isAdmin() {
        Integer role = getCurrentRole();
        return role != null && role == 1;
    }

    private static HttpServletRequest getRequest() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return null;
        }
        return attributes.getRequest();
    }
}
