package cl.fonasa.bas.excepciones;

public class RUNInvalidoException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public RUNInvalidoException() {
	}

	public RUNInvalidoException(String message) {
		super(message);
	}

	public RUNInvalidoException(Throwable cause) {
		super(cause);
	}

	public RUNInvalidoException(String message, Throwable cause) {
		super(message, cause);
	}

	public RUNInvalidoException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}
}
