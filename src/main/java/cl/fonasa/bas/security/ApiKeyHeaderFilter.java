package cl.fonasa.bas.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.filter.OncePerRequestFilter;

public class ApiKeyHeaderFilter extends OncePerRequestFilter {

	private static final String X_API_KEY = "X-API-KEY";
	private static final Logger log = LoggerFactory.getLogger(ApiKeyHeaderFilter.class);

	public ApiKeyHeaderFilter() {
		super();
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		try {

			log.info("viene el X_API_KEY:" + existeJWTToken(request, response));

			if (existeJWTToken(request, response)) {
				String usuario = buscarLlave(request.getHeader(X_API_KEY));
				loginSpringSecurity(usuario);
			} else {
				SecurityContextHolder.clearContext();
			}

			chain.doFilter(request, response);

		} catch (HttpClientErrorException e) {
			e.printStackTrace();
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			((HttpServletResponse) response).sendError(HttpServletResponse.SC_UNAUTHORIZED, e.getLocalizedMessage());
			return;

		} catch (AccessDeniedException e) {
			e.printStackTrace();
			response.setStatus(HttpServletResponse.SC_FORBIDDEN);
			((HttpServletResponse) response).sendError(HttpServletResponse.SC_FORBIDDEN, e.getLocalizedMessage());
			return;
		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(HttpServletResponse.SC_BAD_GATEWAY);
			((HttpServletResponse) response).sendError(HttpServletResponse.SC_BAD_GATEWAY, e.getLocalizedMessage());
			return;
		}
	}

	private void loginSpringSecurity(String username) {
		Collection<SimpleGrantedAuthority> rolesCollection = new ArrayList<SimpleGrantedAuthority>();
		UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(username, null,
				rolesCollection);
		SecurityContextHolder.getContext().setAuthentication(auth);
	}

	private boolean existeJWTToken(HttpServletRequest request, HttpServletResponse res) {
		String authenticationHeader = request.getHeader(X_API_KEY);

		if (authenticationHeader == null)
			return false;
		return true;
	}

	private String buscarLlave(String llave) {
		HashMap<String, String> llavesLocales = new HashMap<String, String>();
		llavesLocales.put("f52040cf-8d1a-4c76-8036-538563cd8535", "Usuario_1");
		llavesLocales.put("d364558c-e1ff-475c-9587-ca40be110c47", "Usuario_2");
		llavesLocales.put("f339be81-d4a9-4437-b1a5-49acb62a259b", "Usuario_4");
		llavesLocales.put("99f0344b-dcea-4f03-9a21-da7e29ea95ff", "Usuario_3");
		llavesLocales.put("master", "Usuario_5");
		if (llavesLocales.get(llave) == null) {
			throw new AccessDeniedException("Llave no corresponde");
		}
		return llavesLocales.get(llave);
	}

}
