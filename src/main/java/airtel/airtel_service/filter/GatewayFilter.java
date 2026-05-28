package airtel.airtel_service.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class GatewayFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest=(HttpServletRequest) request;
        HttpServletResponse httpServletResponse=(HttpServletResponse) response;

//        Check if the request came from gateway.
        String fromGateway=httpServletRequest.getHeader("X-From-Gateway");
        if(!"true".equals(fromGateway)){
            httpServletResponse.setStatus(403);
            httpServletResponse.getWriter().write("{\"error\":\"Access only through API Gateway\"}");
            System.out.println("My name is Sumit");
            return;
        }

        chain.doFilter(httpServletRequest,httpServletResponse);
    }
}
