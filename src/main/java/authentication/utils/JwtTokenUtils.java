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

@Component
public class JwtTokenUtils {

    @Value("${jwt.secretAccess}")
    private String secretAccess;

    @Value("${jwt.secretRefresh}")
    private String secretRefresh;

    private SecretKey keyAccess;
    private SecretKey keyRefresh;

    @Value("${jwt.lifetime.access}")
    private Duration lifetimeAccess;

    @Value("${jwt.lifetime.refresh}")
    private Duration lifetimeRefresh;

    @PostConstruct
    public void initSecretAccessKey() {
        keyAccess = Keys.hmacShaKeyFor(HexFormat.of().parseHex(secretAccess));
    }

    @PostConstruct
    public void initSecretRefreshKey() {
        keyRefresh = Keys.hmacShaKeyFor(HexFormat.of().parseHex(secretAccess));
    }

    public String generateAccessToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        claims.put("roles", roles);
        Date issuredate = new Date();
        Date expiredDate = new Date(issuredate.getTime() + lifetimeAccess.toMillis());
        return Jwts.builder()
                .claims()
                .subject(userDetails.getUsername())
                .issuedAt(issuredate)
                .expiration(expiredDate)
                .add("type", "access")
                .add(claims)
                .and()
                .signWith(keyAccess)
                .compact();
    }

    public String generateRefreshToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        Date issuredate = new Date();
        Date expiredDate = new Date(issuredate.getTime() + lifetimeRefresh.toMillis());
        return Jwts.builder()
                .claims()
                .subject(userDetails.getUsername())
                .issuedAt(issuredate)
                .expiration(expiredDate)
                .add("type", "refresh")
                .add(claims)
                .and()
                .signWith(keyRefresh)
                .compact();
    }

//    private Claims getAllClaimsFromToken(String token) {
//        return Jwts.parser()
//                .verifyWith(keyAccess)
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//    public String getUsername(String token) {
//        return getAllClaimsFromToken(token).getSubject();
//    }
//
//    public List<String> getRoles(String token) {
//        return getAllClaimsFromToken(token).get("roles", List.class);
//    }
//
//    public boolean isValidToken(String token) throws JwtException {
//            Date expiration = getAllClaimsFromToken(token).getExpiration();
//            return expiration.after(new Date());
//    }
}
