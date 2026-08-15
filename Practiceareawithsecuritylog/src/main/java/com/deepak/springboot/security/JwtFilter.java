package com.deepak.springboot.security;
 
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
 
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
 
@Component
public class JwtFilter extends OncePerRequestFilter {
	@Autowired
	public JwtUtil jwUtil;
 
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
	
		String path = request.getRequestURI();
		
		if(path.equals("/users/create") || path.equals("/auth/login")) {
			filterChain.doFilter(request, response);
			return;
		}
		
	
	
	String authHeader = request.getHeader("Authorization");
	
	if(authHeader == null || !authHeader.startsWith("Bearer ")) {
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}
	
	String token = authHeader.substring(7);
	if(!jwUtil.validateToken(token)) {
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		return;
	}
	String email = jwUtil.extractEmail(token);
	String role = jwUtil.extractRole(token);
	List<SimpleGrantedAuthority> authorities = new ArrayList<SimpleGrantedAuthority>();
	SimpleGrantedAuthority sg = new SimpleGrantedAuthority("ROLE_"+role);
	
	authorities.add(sg);
	System.out.println("authorities: "+authorities);
	UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(email,null,authorities);
	SecurityContextHolder.getContext().setAuthentication(auth);
	
	filterChain.doFilter(request, response);
		
	}
 
}
 
 