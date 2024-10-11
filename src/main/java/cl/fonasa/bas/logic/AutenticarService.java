package cl.fonasa.bas.logic;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.stereotype.Service;

import cl.fonasa.jpa.entities.CredencialClienteEntity;
import cl.fonasa.jpa.repositories.CredencialClienteRepository;

@Service
public class AutenticarService {

	private static final String CREDENCIAL_ACTIVA = "ACTIVO";
	private static final String PROBLEMA_EN_CREDENCIAL = "PROBLEMA EN CREDENCIAL";
	@Autowired
	private CredencialClienteRepository clienteRepository;

	public void autenticarCliente(String grantType, String scope, String username, String clientId, String clientSecret,
			String password) {

		Optional<CredencialClienteEntity> registro = clienteRepository.findById(clientId);

		if (registro.isPresent()) {
			CredencialClienteEntity credencialEncontrada = registro.get();

			validarBloqueoCredencial(credencialEncontrada);

			if (scope.equals(credencialEncontrada.getScope())
					&& clientSecret.equals(credencialEncontrada.getClientSecret())
					&& username.equals(credencialEncontrada.getRutEntidad())
					&& password.equals(credencialEncontrada.getClave())) {

			} else {
				throw new AuthenticationCredentialsNotFoundException(PROBLEMA_EN_CREDENCIAL);
			}

		} else {
			throw new AuthenticationCredentialsNotFoundException(PROBLEMA_EN_CREDENCIAL);
		}
	}

	public void autenticarBasic(String user, String pass) throws AuthenticationCredentialsNotFoundException {
		try {
			CredencialClienteEntity registro = clienteRepository.findByUsuarioPassword(user, pass);
			if (registro != null) {
				validarBloqueoCredencial(registro);
			} else {
				throw new AuthenticationCredentialsNotFoundException(PROBLEMA_EN_CREDENCIAL);
			}
		} catch (Exception e) {
			throw new AuthenticationCredentialsNotFoundException(PROBLEMA_EN_CREDENCIAL);
		}
	}

	private void validarBloqueoCredencial(CredencialClienteEntity credencialEncontrada) {
		if (!credencialEncontrada.getEstado().equals(CREDENCIAL_ACTIVA)) {
			throw new AuthenticationCredentialsNotFoundException(PROBLEMA_EN_CREDENCIAL);
		}
	}
}
