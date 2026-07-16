//package com.code.task.filer;
//
//import io.github.bucket4j.Bandwidth;
//import io.github.bucket4j.Bucket;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.context.annotation.Bean;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Component
//public class RateLimiter extends OncePerRequestFilter {
//
//    private static final Map<String,Bucket> bucket=new ConcurrentHashMap<>();
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//        String ip=request.getRemoteAddr();
//
//        Bucket buc = bucket.computeIfAbsent(ip, k -> createBucket());
//
//        if (buc.tryConsume(1)) {
//            filterChain.doFilter(request, response);
//        } else {
//            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
//            response.setContentType("application/json");
//
//            response.getWriter().write("""
//                    {
//                      "status":429,
//                      "message":"Too many attempts. Try again later."
//                    }
//                    """);
//        }
//
//
//
//    }
//
//    public Bucket createBucket(){
//        Bandwidth limit = Bandwidth.builder()
//                .capacity(5)
//                .refillGreedy(5, Duration.ofMinutes(1))
//                .build();
//        return Bucket.builder()
//                .addLimit(limit).build();
//    }
//}
