package com.chinaunicom.ams.common.filter;

import com.chinaunicom.ams.common.constant.Constants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;
import org.springframework.web.util.WebUtils;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Objects;

/**
 * 自定义HttpTraceFilter, 用于Servlet请求监控
 * <p>
 */
@Slf4j
@Order(Ordered.LOWEST_PRECEDENCE - 10)
@Component
@WebFilter(filterName = "convertFilter", urlPatterns = "/*")
public class HttpTraceLogFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        if (!isRequestValid(request)) {
            filterChain.doFilter(request, response);
            return;
        }
        if (!(request instanceof ContentCachingRequestWrapper)) {
            request = new ContentCachingRequestWrapper(request);
        }
        if (!(response instanceof ContentCachingResponseWrapper)) {
            response = new ContentCachingResponseWrapper(response);
        }
        try {
            filterChain.doFilter(request, response);
        } finally {

            String ip = request.getHeader("x-forwarded-for");
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("PRoxy-Client-IP");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("WL-Proxy-Client-IP");
            }
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
            }
            String requestURI = request.getRequestURI();
            String authHeader = request.getHeader(Constants.AUTH_HEADER_KEY);

            StringBuilder traceLog = new StringBuilder("请求监控：")
                    .append("\n").append("调用者IP地址:").append(ip)
                    .append("\n").append("Token:").append(authHeader)
                    .append("\n").append("RequestURI:").append(requestURI)
                    .append("\n").append("QueryString:").append(request.getQueryString());
            if (!requestURI.contains("/static/") && !requestURI.contains("swagger") && !requestURI.contains("api-docs")) {
                String requestBody = getRequestBody(request).replaceAll("\r\n", "");
                String responseBody = getResponseBody(response).replaceAll("\r\n", "").replaceAll("\\s", "");
                if (StringUtils.hasLength(requestBody)) {
                    traceLog.append("\n").append("RequestBody:").append(requestBody);
                }
                if (StringUtils.hasLength(responseBody)) {
                    traceLog.append("\n").append("ResponseBody:").append(responseBody);
                }
            }
            updateResponse(response);
            log.trace(traceLog.toString());
        }
    }

    private boolean isRequestValid(HttpServletRequest request) {
        try {
            String requestUri = request.getRequestURI().toString();
            if (requestUri.equals("/") || requestUri.contains(".html") || requestUri.contains("/webjars") || requestUri.contains("/dist")
                    || requestUri.contains("swagger") || requestUri.contains("/static/") || requestUri.contains("/templates")
                    || requestUri.contains("/chockIn") || requestUri.contains("/uploadImage"))  {
                return false;
            }
            new URI(request.getRequestURL().toString());
            return true;
        } catch (URISyntaxException ex) {
            return false;
        }
    }

    private String getRequestBody(HttpServletRequest request) {
        String requestBody = "";
        ContentCachingRequestWrapper wrapper = WebUtils.getNativeRequest(request, ContentCachingRequestWrapper.class);
        if (wrapper != null) {
            try {
                requestBody = new String(wrapper.getContentAsByteArray(), wrapper.getCharacterEncoding());
            } catch (IOException e) {
            }
        }
        return requestBody;
    }

    private String getResponseBody(HttpServletResponse response) {
        String responseBody = "";
        ContentCachingResponseWrapper wrapper = WebUtils.getNativeResponse(response, ContentCachingResponseWrapper.class);
        if (wrapper != null) {
            try {
                responseBody = new String(wrapper.getContentAsByteArray(), wrapper.getCharacterEncoding());
            } catch (IOException e) {
            }
        }
        return responseBody;
    }

    /**
     * 过滤器如果获取返回信息里面的内容, 需要重新写回去, 否则返回的应答信息为空!!!切记!!!
     *
     * @param response
     * @throws IOException
     */
    private void updateResponse(HttpServletResponse response) throws IOException {
        ContentCachingResponseWrapper responseWrapper = WebUtils.getNativeResponse(response, ContentCachingResponseWrapper.class);
        Objects.requireNonNull(responseWrapper).copyBodyToResponse();
    }

}