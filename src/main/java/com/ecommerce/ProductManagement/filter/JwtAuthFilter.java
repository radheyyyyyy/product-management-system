package com.ecommerce.ProductManagement.filter;

import com.ecommerce.ProductManagement.service.JwtService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;
import java.security.SignatureException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    JwtService jwtService;
    UserDetailsService userDetailsService;
    HandlerExceptionResolver handlerExceptionResolver;
    public JwtAuthFilter(JwtService jwtService, UserDetailsService userDetailsService, @Qualifier("handlerExceptionResolver") HandlerExceptionResolver handlerExceptionResolver){
        this.handlerExceptionResolver=handlerExceptionResolver;
        this.jwtService=jwtService;
        this.userDetailsService=userDetailsService;
    }
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            String accessToken = request.getHeader("Authorization");
            if (accessToken == null || !accessToken.startsWith("Bearer ")) {

                filterChain.doFilter(request, response);
                return;
            }
            String parsedToken = accessToken.substring(7);
            String userEmail;

            userEmail = jwtService.extractAllClaims(parsedToken).getSubject();
            UserDetails user = userDetailsService.loadUserByUsername(userEmail);
            if (!jwtService.isTokenValid(parsedToken, user)) {
                filterChain.doFilter(request, response);
                return;
            }
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    user, null, user.getAuthorities()
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);
            filterChain.doFilter(request, response);
        }
        catch (UsernameNotFoundException userEx){
            handlerExceptionResolver.resolveException(request,response,null,userEx);
        }
        catch (ExpiredJwtException e){
            handlerExceptionResolver.resolveException(request,response,null,e);
        }
        catch (JwtException ex){
            handlerExceptionResolver.resolveException(request,response,null,ex);
        }
    }
}
