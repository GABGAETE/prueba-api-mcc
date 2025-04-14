package cl.fonasa.bas.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import cl.fonasa.bas.auth.ConstantesAuth;
import cl.fonasa.bas.util.Constantes;

@EnableWebSecurity
@Configuration
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

	// Configuracion de la seguridad.

	@Value("${cl.fonasa.token.key}")
	private String tokenKeyConstante;
	
	/*
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http.csrf().disable()
				.addFilterAfter(new OAuthAuthorizationFilter(tokenKeyConstante),
						UsernamePasswordAuthenticationFilter.class)
				.authorizeRequests().antMatchers(HttpMethod.POST, Constantes.API_TOKEN).permitAll().anyRequest()
				.authenticated();
	}

	@Override
	public void configure(WebSecurity web) throws Exception {
		web.ignoring().antMatchers("/public/**", "/error", "/health-check", "/actuator/**", "/api-docs", 
		ConstantesAuth.API_TOKEN, "/recurso/credencial/**", "/api/oauth/**");
	}
	*/
	
	@Override
	protected void configure(HttpSecurity http) throws Exception {
	    http.csrf().disable()
	        .addFilterAfter(new OAuthAuthorizationFilter(tokenKeyConstante),
	                        UsernamePasswordAuthenticationFilter.class)
	        .authorizeRequests()
	            .antMatchers(
	                HttpMethod.POST, Constantes.API_TOKEN,
	                "/v2/api-docs",
	                "/api/telemedicina/**",
	                "/swagger-resources/**",
	                "/swagger-ui/**",
	                "/swagger-ui.html",
	                "/webjars/**"
	            ).permitAll()
	        .anyRequest()
	            .authenticated();
	}
	
	@Override
	public void configure(WebSecurity web) throws Exception {
	    web.ignoring().antMatchers(
	        "/public/**",
	        "/api/telemedicina/**",
	        "/error",
	        "/health-check",
	        "/actuator/**",
	        "/api-docs",
	        "/v2/api-docs",
	        "/swagger-resources/**",
	        "/swagger-ui/**",
	        "/swagger-ui.html",
	        "/webjars/**",
	        ConstantesAuth.API_TOKEN,
	        "/recurso/credencial/**"
	    );
	}	
	
	
}