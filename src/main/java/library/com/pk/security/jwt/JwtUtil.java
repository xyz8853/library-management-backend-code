//package library.com.pk.security.jwt;
//
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//
//import java.security.Key;
//import java.util.Date;
//
//public class JwtUtil {
//
//    private static final String SECRET =
//            "mysecretkeymysecretkeymysecretkey12345";
//
//    private static final Key KEY =
//            Keys.hmacShaKeyFor(SECRET.getBytes());
//
//    // Generate Token
//    public static String generateToken(String username) {
//
//        return Jwts.builder()
//                .setSubject(username)
//                .setIssuedAt(new Date())
//                .setExpiration(
//                        new Date(System.currentTimeMillis() + 1000 * 60 * 60)
//                )
//                .signWith(KEY, SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    // Extract Username
//    public static String extractUsername(String token) {
//
//        Claims claims = Jwts.parserBuilder()
//                .setSigningKey(KEY)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//
//        return claims.getSubject();
//    }
//
//    // Validate Token
//    public static boolean validateToken(String token, String username) {
//
//        String extractedUsername = extractUsername(token);
//
//        return extractedUsername.equals(username);
//    }
//}