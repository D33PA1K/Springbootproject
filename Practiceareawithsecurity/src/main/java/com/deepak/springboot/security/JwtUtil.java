package com.deepak.springboot.security;
 
import java.util.Date;
 
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
 
@Component
public class JwtUtil {
	private String SECRET ="mysecretkeyiswertyuiosdfghjkxcvbnfghjkhgdjfdjgddghhgmjgdfhf";
	
	public String generateToken(String email, String role) {
		
		return Jwts.builder() //create the build object
				.setSubject(email)
				.claim("roles",role)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*60))
				.signWith(SignatureAlgorithm.HS256,SECRET)
				.compact();
				
	}
	
	public String extractEmail(String token) {
		return Jwts.parser()
				.setSigningKey(SECRET)
				.parseClaimsJws(token) // it has three parts which is header(algorithm information) , payload , signature
				.getBody() 
				.getSubject();
	}
	public String extractRole(String token) {
		return Jwts.parser()
				.setSigningKey(SECRET)
				.parseClaimsJws(token) // it has three parts which is header(algorithm information) , payload , signature
				.getBody() 
				.get("roles",String.class);
	}
	public boolean validateToken(String token) {
		try {
			Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token);
			//parser - reads the jwt token
			//setsigninkey -  methods checks if the token was created using same secret key or not
			//parseClaimsJws-it will check signature, exp date and if it is not valid then it will throw the exception
			return true;
		}
		catch(Exception e) {
			return false;
		}
	}
}
 