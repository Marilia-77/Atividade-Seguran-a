package com.marilia.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfig {
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		http
		.csrf(csrf -> csrf.disable() )
		.authorizeHttpRequests((requests) -> requests				
				.requestMatchers(HttpMethod.POST,
						"/usuarios")
				.permitAll()
				
				.requestMatchers(HttpMethod.GET,
						"/funcionarios/**",
						"/setores/**")
				.hasAnyRole("ADMIN","CONSULTA")
			
				.requestMatchers(HttpMethod.POST,
						"/funcionarios/**",
						"/setores/**")
				.hasRole("ADMIN")
				
				.requestMatchers(HttpMethod.DELETE,
						"/funcionarios/**",
						"/setores/**")
				.hasAnyRole("ADMIN")
				
				.anyRequest().authenticated()
						
						)
		
						.httpBasic(Customizer.withDefaults());
		return http.build();

	}
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
