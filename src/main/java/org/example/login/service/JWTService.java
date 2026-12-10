package org.example.login.service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JWTService {

    private final SecretKey signingKey;//اینم امضای توکن
    private final String issuer;//مشخص می‌کند صادرکننده توکن چه کسی است.
    private final long expiration;//مدت اعتبار زمان توکن

    public  JWTService(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.issuer}") String issuer,
            @Value("${jwt.access-token-expiration}") long expiration
    ) {

        byte [] keyBytes = Decoders.BASE64.decode(secret);

        this.signingKey= Keys.hmacShaKeyFor(keyBytes);

        this.issuer = issuer;

        this.expiration = expiration;
    }

    // Generate JWT
    public String generateToken(UserDetails userDetails) {

        Date now = new Date();

        Date expirationDate =
                new Date(now.getTime() + expiration);

        return Jwts.builder()

                .subject(userDetails.getUsername())

                .issuer(issuer)

                .issuedAt(now)

                .expiration(expirationDate)

                .signWith(signingKey, Jwts.SIG.HS256)

                .compact();//تمام اطلاعات تنظیم‌شده را به یک JWT فشرده و نهایی تبدیل می‌کند و به‌صورت String برمی‌گرداند.
    }



    // Extract username from JWT
    public String extractUsername(String token) {

        return extractAllClaims(token).getSubject();
    }

    // Extract all claims from JWT
    private Claims extractAllClaims(String token){
return Jwts.parser().verifyWith(signingKey).requireIssuer(issuer).build().parseSignedClaims(token).getPayload();



}

    // Validate JWT
    public boolean isTokenValid(String token, UserDetails userDetails) {

        try {

            Claims claims = extractAllClaims(token);

            String username = claims.getSubject();

            return username.equals(userDetails.getUsername())
                    && claims.getExpiration().after(new Date());

        } catch (JwtException | IllegalArgumentException e) {

            return false;
        }
    }
}

//ین کلاس ابزارهایی برای ساخت کلیدهای رمزنگاری در اختیار ما قرار می‌دهد.کلاس key








