package cr.melany.pasteleria.config;

import cr.melany.pasteleria.repository.UsuarioRepository;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SeguridadConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(UsuarioRepository repo) {
        return username -> repo.findByUsername(username).filter(u -> u.isActivo()).map(u -> User.withUsername(u.getUsername()).password(u.getPassword()).authorities(u.getRoles().stream().map(r -> "ROLE_" + r.getNombre()).toArray(String[]::new)).build()).orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado o inactivo."));
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(a -> a.requestMatchers("/", "/index", "/login", "/registro/**", "/postres/catalogo", "/consultas/postres", "/consultas/categoria", "/consultas/precio", "/css/**", "/js/**", "/img/**", "/webjars/**", "/acceso_denegado").permitAll().requestMatchers("/carrito/**", "/pedidos/**").hasRole("CLIENTE").requestMatchers("/postres/**", "/categorias/**", "/usuarios/**", "/consultas/reporte").hasRole("ADMIN").anyRequest().authenticated()).formLogin(f -> f.loginPage("/login").defaultSuccessUrl("/", true).permitAll()).logout(l -> l.logoutSuccessUrl("/").permitAll()).exceptionHandling(e -> e.accessDeniedPage("/acceso_denegado"));
        return http.build();
    }
}
