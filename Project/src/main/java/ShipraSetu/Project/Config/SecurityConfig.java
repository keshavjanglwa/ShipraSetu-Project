package ShipraSetu.Project.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SecurityConfig implements WebMvcConfigurer {

    @Bean
    PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }
 
    @Bean
    SecurityFilterChain filter(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.ignoringRequestMatchers("/admin/register"))
        .authorizeHttpRequests(a -> a
                .requestMatchers("/login", "/register" ,"/admin/register").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/hotel/**").hasRole("OWNER")
                .requestMatchers("/volunteer/**").hasAnyRole("VOLUNTEER" , "ADMIN")
                .requestMatchers("/user/**").hasRole("USER")
                .anyRequest().authenticated()).httpBasic(Customizer.withDefaults())
            .formLogin(f -> f.loginPage("/login")
            .usernameParameter("email")
            .passwordParameter("password")
            .defaultSuccessUrl("/home-page", true)
            .permitAll())
            .logout(l -> l.logoutSuccessUrl("/login?logout"));
        return http.build();
    }
}
 

