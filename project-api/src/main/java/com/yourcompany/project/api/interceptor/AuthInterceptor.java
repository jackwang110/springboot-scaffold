package com.yourcompany.project.api.interceptor;

import com.yourcompany.project.common.result.Result;
import com.yourcompany.project.common.utils.StringUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;

@Slf4j
@Component
public class AuthInterceptor implements HandlerInterceptor {

    private static final String TOKEN_HEADER = "Authorization";
    private static final String TOKEN_PREFIX = "Bearer ";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String token = request.getHeader(TOKEN_HEADER);

        if (StringUtil.isEmpty(token)) {
            sendUnauthorizedResponse(response, "Missing authentication token");
            return false;
        }

        if (!token.startsWith(TOKEN_PREFIX)) {
            sendUnauthorizedResponse(response, "Invalid token format");
            return false;
        }

        String tokenValue = token.substring(TOKEN_PREFIX.length());

        if (!validateToken(tokenValue)) {
            sendUnauthorizedResponse(response, "Invalid or expired token");
            return false;
        }

        String userId = getUserIdFromToken(tokenValue);
        request.setAttribute("userId", userId);

        log.debug("Authentication successful for user: {}", userId);
        return true;
    }

    private boolean validateToken(String token) {
        return StringUtil.isNotEmpty(token) && token.length() >= 10;
    }

    private String getUserIdFromToken(String token) {
        return "user_001";
    }

    private void sendUnauthorizedResponse(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        Result<Object> errorResult = Result.error(HttpStatus.UNAUTHORIZED.value(), message);
        response.getWriter().write(errorResult.toString());
    }
}
