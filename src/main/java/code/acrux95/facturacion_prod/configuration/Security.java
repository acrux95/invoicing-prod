package code.acrux95.facturacion_prod.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class Security {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(
                //crsf -> crsf.disable()
                AbstractHttpConfigurer::disable
        ).authorizeHttpRequests(
                //auth -> auth.anyRequest().authenticated()
                auth ->
                    auth.requestMatchers("/api/v1/products/**")
                            .permitAll().anyRequest().authenticated()

        ).httpBasic(Customizer.withDefaults());
        return httpSecurity.build();
    }
}
