package com.printhub.util;
import com.printhub.entity.User;
import com.printhub.context.UserContext;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class JwtUtil {
    private final SecretKey key;
    private final long expiration;
    public JwtUtil(@Value("${jwt.secret}") String secret,@Value("${jwt.expiration:7200000}") long expiration) {
        key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiration=expiration;
    }
    public String sign(User u) {
        long now=System.currentTimeMillis();
        return Jwts.builder().subject(u.getId().toString()).claim("username",u.getUsername()).claim("role",u.getRole())
            .issuedAt(new Date(now)).expiration(new Date(now+expiration)).signWith(key,Jwts.SIG.HS256).compact();
    }
    public UserContext parse(String token) {
        var claims=Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
        return new UserContext(Long.parseLong(claims.getSubject()),claims.get("role",String.class));
    }
}
