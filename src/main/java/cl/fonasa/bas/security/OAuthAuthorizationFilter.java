package cl.fonasa.bas.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.filter.OncePerRequestFilter;

import cl.fonasa.bas.util.Constantes;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;

// una instancia de esta clase se ejecutara cada vez que se haga un request al proyecto
public class OAuthAuthorizationFilter extends OncePerRequestFilter {

	private static final Logger log = LoggerFactory.getLogger(OAuthAuthorizationFilter.class);

	private String tokenKeyConstante;

	public OAuthAuthorizationFilter(String key) {
		super();
		this.tokenKeyConstante = key;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		try {

			log.debug("viene el token? " + existeJWTToken(request, response));

			if (existeJWTToken(request, response)) {
				Claims claims = validarTokenJWT(request);
				if (claims.get("authorities") != null) {
					setUpSpringAuthentication(claims);
				} else {
					SecurityContextHolder.clearContext();
				}
			}

			chain.doFilter(request, response);

		} catch (HttpClientErrorException e) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED, e.getLocalizedMessage());
			return;
		} catch (ExpiredJwtException e) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED, e.getLocalizedMessage());
			return;
		} catch (SignatureException e) {
			response.setStatus(HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE);
			((HttpServletResponse) response).sendError(HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE,
					e.getLocalizedMessage());
			return;
		} catch (MalformedJwtException e) {
			response.setStatus(HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE);
			((HttpServletResponse) response).sendError(HttpServletResponse.SC_REQUESTED_RANGE_NOT_SATISFIABLE,
					e.getLocalizedMessage());
			return;

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(HttpServletResponse.SC_BAD_GATEWAY);
			((HttpServletResponse) response).sendError(HttpServletResponse.SC_BAD_GATEWAY, e.getLocalizedMessage());
			
			return;
		}
	}

	private Claims validarTokenJWT(HttpServletRequest request) {
		String jwtToken = request.getHeader(Constantes.HEADER).replace(Constantes.BEARER, "");
		//log.info("llave-jwt:" + tokenKeyConstante);
		return Jwts.parser().setSigningKey(tokenKeyConstante.getBytes()).parseClaimsJws(jwtToken).getBody();
	}

	/**
	 * Metodo para autenticarnos dentro del flujo de Spring
	 * 
	 * @param claims
	 */
	private void setUpSpringAuthentication(Claims claims) {
		// List<SimpleGrantedAuthority> authorities = (List<SimpleGrantedAuthority>)
		// claims.get(Constantes.AUTHORITIES);
		Collection<SimpleGrantedAuthority> rolesCollection = new ArrayList<SimpleGrantedAuthority>();
		UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(claims.getSubject(), null,
				rolesCollection);
		SecurityContextHolder.getContext().setAuthentication(auth);
	}

	private boolean existeJWTToken(HttpServletRequest request, HttpServletResponse res) {
		String authenticationHeader = request.getHeader(Constantes.HEADER);
		log.debug("token encontrado: " + authenticationHeader);
		if (authenticationHeader == null || !authenticationHeader.startsWith(Constantes.BEARER))
			return false;
		return true;
	}

}
