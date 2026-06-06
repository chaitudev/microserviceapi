package com.example.eventGatewayService.trace;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;
import jakarta.servlet.*;

@Component
public class TraceFilter implements Filter {

    public static final String TRACE_ID = "traceId";

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        String traceId =
                req.getHeader("X-Trace-Id");

        if(traceId == null){
            traceId = UUID.randomUUID().toString();
        }

        MDC.put(TRACE_ID, traceId);

        try {
            chain.doFilter(request,response);
        }
        finally {
            MDC.clear();
        }
    }
}
