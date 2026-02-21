package com.TaskManagementSystem.Security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${app.jwt.secret}")
	private String secret;

	@Value("${app.jwt.expiration-ms}")
	private long expirationMs;

	private SecretKey key() {
		return Keys.hmacShaKeyFor(secret.getBytes());
	}

	public String generateToken(String email, String role) {
		Date now = new Date();
		Date exp = new Date(now.getTime() + expirationMs);

		return Jwts.builder().setSubject(email).claim("role", role).setIssuedAt(now).setExpiration(exp).signWith(key())
				.compact();
	}

	public boolean isValid(String token) {
		try {
			return claims(token).getExpiration().after(new Date());
		} catch (Exception e) {
			return false;
		}
	}

	public String extractEmail(String token) {
		return claims(token).getSubject();
	}

	public String extractRole(String token) {
		Object r = claims(token).get("role");
		return r == null ? null : r.toString();
	}

	private Claims claims(String token) {
		return Jwts.parserBuilder().setSigningKey(key()).build().parseClaimsJws(token).getBody();
	}

}
