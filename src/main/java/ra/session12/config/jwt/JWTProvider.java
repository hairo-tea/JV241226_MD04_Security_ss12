package ra.session12.config.jwt;


import io.jsonwebtoken.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@Slf4j
public class JWTProvider {
    @Value("${jwt.secret-key}")
    private String secret;

    @Value("${jwt.expired}")
    private Long expired;

    // tạo token ,
    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expired))
                .signWith(SignatureAlgorithm.HS512, secret)
                .compact();
    }

    // validate token ,
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(secret).parseClaimsJws(token);
            return true;
        } catch (ExpiredJwtException e) {
            log.error("Failed -> Expired token Message {}", e.getMessage());
        } catch (MalformedJwtException e) {
            log.error("Failed -> Malformed token Message {}", e.getMessage());
        } catch (UnsupportedJwtException e) {
            log.error("Failed -> Unsupported token Message {}", e.getMessage());
        } catch (IllegalArgumentException e) {
            log.error("Failed -> Illegal token Message {}", e.getMessage());
        } catch (SignatureException e) {
            log.error("Failed -> Invalid token Message {}", e.getMessage());
        }
        return false;
    }

    // lấy thông tin từ token
    public String getUsernameFromToken(String token) {
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody().getSubject();
    }
}
