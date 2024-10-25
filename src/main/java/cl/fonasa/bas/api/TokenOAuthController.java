package cl.fonasa.bas.api;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import cl.fonasa.bas.logic.AutenticarService;
import cl.fonasa.bas.auth.RespuestaError;
import cl.fonasa.bas.auth.TokenOauth2DTO;
import cl.fonasa.bas.auth.ConstantesAuth;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@RestController
@RequestMapping(value = "/api/oauth", produces = MediaType.APPLICATION_JSON_VALUE)
public class TokenOAuthController {

	private static final String ISSUER_FONASA = "FONASA";

	private static final String ERROR_GENERAL = "1";

	private static final String ERROR_AUTENTICACION = "2";

	private static final String INVALID_GRANT = "invalid_grant";

	

	private static final int VEINTE_MINUTOS = 1_200_000;

	private static final Logger log = LoggerFactory.getLogger(TokenOAuthController.class);

	@Value("${jwt.firma.rsh}")
	private String jwtFirmaRSH;
	
	@Value("${cl.fonasa.token.key}")
	private String tokenLlave;

	@Value("${cl.fonasa.token.duracion}")
	private int tokenDuracionMS;

	@Autowired
	private AutenticarService autenticarService;

	@PostMapping("/token")
	public ResponseEntity<?> login(@RequestParam("grant_type") String grantType, @RequestParam("scope") String scope,
			@RequestParam("username") String username, @RequestParam("client_id") String clientId,
			@RequestParam("client_secret") String clientSecret, @RequestParam("password") String password) {
		RespuestaError respuesta = new RespuestaError();
		try {
			autenticarService.autenticarCliente(grantType, scope, username, clientId, clientSecret, password);
			String uuidString = generarID(username, clientId);
			String token = generarJWT(username, uuidString, scope);
			TokenOauth2DTO tokenData = new TokenOauth2DTO();
			tokenData.setAccess_token(token);
			tokenData.setScope(scope);
			tokenData.setExpires_in(tokenDuracionMS);
			return new ResponseEntity<>(tokenData, HttpStatus.OK);
		} catch (AuthenticationCredentialsNotFoundException e) {
			respuesta.setError(e.getMessage());
			respuesta.setError_description(ERROR_AUTENTICACION);
		} catch (Exception e) {
			e.printStackTrace();
			respuesta.setError(INVALID_GRANT);
			respuesta.setError_description(ERROR_GENERAL);
		}
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(respuesta);
	}
	
	@PostMapping("/rsh-jwt")
	public ResponseEntity<?> basicJWT(@RequestParam("issuer") String issuer) {
		RespuestaError respuesta = new RespuestaError();
		try {
			String token = getJWTRegistroSocialHogares(issuer);
			TokenOauth2DTO tokenData = new TokenOauth2DTO();
			tokenData.setAccess_token(token);
			tokenData.setExpires_in(VEINTE_MINUTOS);
			return new ResponseEntity<>(tokenData, HttpStatus.OK);
		} catch (AuthenticationCredentialsNotFoundException e) {
			respuesta.setError(e.getMessage());
			respuesta.setError_description(ERROR_AUTENTICACION);
		} catch (Exception e) {
			e.printStackTrace();
			respuesta.setError(INVALID_GRANT);
			respuesta.setError_description(ERROR_GENERAL);
		}
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(respuesta);
	}

	@PostMapping("/refresh")
	public ResponseEntity<?> refresh(HttpServletRequest request) {
		String jwtToken = request.getHeader(ConstantesAuth.HEADER).replace(ConstantesAuth.BEARER, "");
		System.out.println(ConstantesAuth.HEADER.toLowerCase() + ":" + jwtToken);
		jwtToken = jwtToken.replace(ConstantesAuth.BEARER, "");
		Claims dataToken = Jwts.parser().setSigningKey(tokenLlave.getBytes()).parseClaimsJws(jwtToken).getBody();

		String tokenID = dataToken.getId();
		String tokenSubject = dataToken.getSubject();

		List<String> authorities = (List<String>) dataToken.get(ConstantesAuth.AUTHORITIES);

		StringBuilder sbScope = new StringBuilder();
		for (String simpleGrantedAuthority : authorities) {
			sbScope.append(simpleGrantedAuthority + " ");
		}

		String token = generarJWT(tokenSubject, tokenID, sbScope.toString());
		TokenOauth2DTO tokenData = new TokenOauth2DTO();
		tokenData.setAccess_token(token);
		tokenData.setScope(sbScope.toString());
		tokenData.setExpires_in(tokenDuracionMS);
		return new ResponseEntity<>(tokenData, HttpStatus.OK);
	}

	@PostMapping("/validate")
	public String validate() {

		// TO DO identificar los roles por usuario
		SecurityContext securityContext = SecurityContextHolder.getContext();
		Authentication authentication = securityContext.getAuthentication();
		String response = "";
		if (authentication != null) {
			Object principal = authentication.getPrincipal();
			List<SimpleGrantedAuthority> roles = (List<SimpleGrantedAuthority>) authentication.getAuthorities();
			for (GrantedAuthority ga : roles) {
				System.out.println(ga.getAuthority());
			}
			response = "Usuario en token:" + principal.toString();
		} else {
			log.debug("sin usuario");
			response = "sin usuario";
		}

		return response;

	}

	public String generarJWT(String username, String tokenID, String scope) {

		List<GrantedAuthority> grantedAuthorities = buscarRolesUsuario(scope);

		Date fechaFirmado = new Date(System.currentTimeMillis());
		Date fechaExpiracionToken = new Date(System.currentTimeMillis() + tokenDuracionMS);
		String token = Jwts.builder().setId(tokenID).setSubject(username)
				.claim(ConstantesAuth.AUTHORITIES,
						grantedAuthorities.stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList()))
				.setIssuer(ISSUER_FONASA).setIssuedAt(fechaFirmado)
				.setExpiration(fechaExpiracionToken)
				.signWith(SignatureAlgorithm.HS512, tokenLlave.getBytes()).compact();

		return ConstantesAuth.BEARER + " " + token;
	}
	
	public String getJWTRegistroSocialHogares(String issuer) {
		Date fechaExpiracionToken = new Date(System.currentTimeMillis() + VEINTE_MINUTOS);
		String token = Jwts.builder()
				.setIssuer(issuer)
				.setExpiration(fechaExpiracionToken)
				.signWith(SignatureAlgorithm.HS256, jwtFirmaRSH.getBytes()).compact();

		return ConstantesAuth.BEARER + " " + token;
	}



	private List<GrantedAuthority> buscarRolesUsuario(String scope) {
		return AuthorityUtils.commaSeparatedStringToAuthorityList(scope.replace(" ", ","));
	}

	private String generarID(String username, String clientId) {
		UUID uuid = UUID.randomUUID();
		String rnd = uuid.toString().substring(0, 6);
		return username.replace("-", "") + "-" + rnd + "-" + clientId;
	}


	@PostMapping("/portal-beneficiario-jwt")
	public ResponseEntity<?> getJWTPortalBeneficiario(@RequestParam("rut") String rut) {
		RespuestaError respuesta = new RespuestaError();
		try {
			String token = armarTokenPortalBeneficiario(rut);
			TokenOauth2DTO tokenData = new TokenOauth2DTO();
			tokenData.setAccess_token(token);
			tokenData.setExpires_in(VEINTE_MINUTOS);
			return new ResponseEntity<>(tokenData, HttpStatus.OK);
		} catch (AuthenticationCredentialsNotFoundException e) {
			respuesta.setError(e.getMessage());
			respuesta.setError_description(ERROR_AUTENTICACION);
		} catch (Exception e) {
			e.printStackTrace();
			respuesta.setError(INVALID_GRANT);
			respuesta.setError_description(ERROR_GENERAL);
		}
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(respuesta);
	}

	public String armarTokenPortalBeneficiario(String rutPersona) {
		// Variables de entorno
		String CREDENCIAL_JWT_KEY="FONASA";
		String CREDENCIAL_JWT_SECRET="6c92c926-59f2-479b-8759-b8ee4bdcae4d";
		// String ALGORITMO="HS512";
		Date fechaExpiracionToken = new Date(System.currentTimeMillis() + VEINTE_MINUTOS);
		String JTI = "Proxy-Sec-Beneficiario";
		String[] authorities = {"ROLE_USER"};
		String token = Jwts.builder()
				// .setIssuer(rutPersona)
				.setSubject(rutPersona)
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(fechaExpiracionToken)
				.setId(JTI)
				.claim("authorities", authorities)
				.signWith(SignatureAlgorithm.HS512, CREDENCIAL_JWT_SECRET.getBytes()).compact();

		return ConstantesAuth.BEARER + " " + token;
	}

}
