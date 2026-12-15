package com.enterprise.java.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.enterprise.java.services.MyUserDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// Inject the existing @Service bean instead of creating a second UserDetailsService
	@Autowired
	private MyUserDetailsService myUserDetailService;

	@Bean
	public AuthenticationManager authenticationManager() {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(myUserDetailService);
		authenticationProvider.setPasswordEncoder(passwordEncoder());
		return new ProviderManager(authenticationProvider);
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(auth -> auth
				.requestMatchers("/").permitAll()
				.requestMatchers("/error").permitAll()
				.requestMatchers("/css/**", "/images/**", "/js/**").permitAll()
				.requestMatchers("/books").permitAll()
				.requestMatchers("/books/{id}").permitAll()
				.requestMatchers("/addBook", "/saveBook").hasAnyRole("ADMIN")
				.requestMatchers("/api/reviews").permitAll()
				.requestMatchers("/reviews/**").permitAll()
				.requestMatchers("/showReviews/**").permitAll()
				.requestMatchers("/reviewform/**", "/saveReview").hasAnyRole("USER", "ADMIN")
				.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults())
				.formLogin(Customizer.withDefaults())
				.logout(logout -> logout
						.logoutSuccessUrl("/")
						.permitAll());

		http.csrf((csrf) -> csrf.disable());
		http.headers((headers) -> headers.frameOptions((frame) -> frame.sameOrigin()));

		return http.build();
	}
}
