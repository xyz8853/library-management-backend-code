//package securityConfig;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class SecurityConfig {
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//            .csrf(csrf -> csrf.disable()) // Disable CSRF for REST API
//            .authorizeHttpRequests(auth -> auth
//
//                // Public APIs
//                .requestMatchers("/**").permitAll()
//
//                // Admin APIs
//                .requestMatchers("/admin/**").hasRole("ADMIN")
//
//                // User APIs
//                .requestMatchers("/user/**").hasAnyRole("USER", "ADMIN")
//
//                // All other APIs need authentication
//                .anyRequest().authenticated()
//            )
//
//            // Basic Authentication
//            .httpBasic(Customizer.withDefaults());
//
//        return http.build();
//    }
//
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//}
package library.com.pk.security.config;

