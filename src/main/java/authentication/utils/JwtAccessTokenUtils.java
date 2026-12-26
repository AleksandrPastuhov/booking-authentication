package authentication.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.*;
import java.util.jar.JarException;

@Component
public class JwtAccessTokenUtils {

    @Value("${jwt.secret}")
    private String secret;

    private SecretKey key;

    @Value("${jwt.lifetime.access}")
    private Duration lifetime;

    @PostConstruct
    public void initSecretKey() {
        key = Keys.hmacShaKeyFor(HexFormat.of().parseHex(secret));
    }

    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        claims.put("roles", roles);
        Date issuredate = new Date();
        Date expiredDate = new Date(issuredate.getTime() + lifetime.toMillis());
        return Jwts.builder()
                .claims()
                .subject(userDetails.getUsername())
                .issuedAt(issuredate)
                .expiration(expiredDate)
                .add("type", "access")
                .add(claims)
                .and()
                .signWith(key)
                .compact();
    }

    private Claims getAllClaimsFromToken(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getUsername(String token) {
        return getAllClaimsFromToken(token).getSubject();
    }

    public List<String> getRoles(String token) {
        return getAllClaimsFromToken(token).get("roles", List.class);
    }

    public boolean isValidToken(String token) throws JwtException {
            Date expiration = getAllClaimsFromToken(token).getExpiration();
            return expiration.after(new Date());
    }
}
