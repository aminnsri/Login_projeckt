package org.example.login.Security;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.example.login.service.JWTService;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

@Component
@AllArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private CustomUserDetailsService customUserDetailsService;
    private JWTService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String token = null;
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (int i = 0; i < cookies.length; i++) {
                if (cookies[i].getName().equals("token")) {
                    token = cookies[i].getValue();
                    break;
                }
            }

        }
        //برسی اینکه ایا توکن احراز هویت شده یا نه و اینکه ایا اصلا توکن وجود داره
        if (token != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            try {
                String usrename = jwtService.extractUsername(token);
                UserDetails userDetails = customUserDetailsService.loadUserByUsername(usrename);

                if (jwtService.isTokenValid(token, userDetails)) {
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails,
                            null, userDetails.getAuthorities());

                    authentication.setDetails(new WebAuthenticationDetailsSource()       //یک کلاس از Spring Security است که وظیفه‌اش ساختن اطلاعات تکمیلی مربوط به درخواست HTTP است.
                            .buildDetails(request)
                    );
                    SecurityContextHolder.getContext().setAuthentication(authentication);


                }

            } catch (JwtException | IllegalArgumentException e) {
                SecurityContextHolder.clearContext();

            }

        }
        filterChain.doFilter(request, response);//درخواست را به مراحل بعدی می‌فرستد.

    }
}
