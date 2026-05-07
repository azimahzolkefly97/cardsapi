package com.example.cardsapi.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component // Tells Spring to automatically load this filter
public class LoggingFilter implements Filter {

    // This creates our logger instance to print to the console/log file
    private static final Logger logger = LoggerFactory.getLogger(LoggingFilter.class);

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        // 1. Log the incoming REQUEST
        logger.info(">>> REQUEST: Method: {} | URI: {}", req.getMethod(), req.getRequestURI());

        // Continue processing the request (send it to our Controller)
        chain.doFilter(request, response);

        // 2. Log the outgoing RESPONSE
        logger.info("<<< RESPONSE: Status: {} | URI: {}", res.getStatus(), req.getRequestURI());
    }
}