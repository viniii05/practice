package com.tcs.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//			http.authorizeHttpRequests(authorize -> authorize.anyRequest().permitAll());
		http.csrf(customizer -> customizer.disable());

		http.authorizeHttpRequests((authorize) -> 
		authorize.requestMatchers("/root/inbox").hasAnyRole("USER"));

		http.authorizeHttpRequests((authorize) -> 
		authorize.requestMatchers("/root/management").hasAnyRole("ADMIN"));

		http.authorizeHttpRequests((authorize) -> 
		authorize.requestMatchers("/root/all").permitAll());

//		http.authorizeHttpRequests(request -> request.anyRequest().authenticated());
		http.formLogin(Customizer.withDefaults());
		http.httpBasic(Customizer.withDefaults());

		http.sessionManagement(session -> 
		session.sessionCreationPolicy(SessionCreationPolicy.ALWAYS));
		return http.build();

	}

	@Bean
	public UserDetailsService userDetailsService() {
		UserDetails user = User.withDefaultPasswordEncoder()
				.username("vini").password("000000").roles("USER").build();

		UserDetails user2 = User.withDefaultPasswordEncoder()
				.username("bond").password("james").roles("ADMIN").build();
		return new InMemoryUserDetailsManager(user, user2);
	}

}
