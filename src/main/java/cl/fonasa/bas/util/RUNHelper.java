package cl.fonasa.bas.util;

import cl.fonasa.bas.excepciones.RUNInvalidoException;

public class RUNHelper {

//	public static void main(String[] args) {
//validarRUN("703774008");
//System.out.println("ok");
//	}

	public static void validarRUN(String rut) throws RUNInvalidoException {
		/* 9 */ boolean validacion = false;

		try {
			rut = rut.toUpperCase();
			rut = rut.replace(".", "");
			rut = rut.replace("-", "");
			int rutAux = Integer.parseInt(rut.substring(0, rut.length() - 1));

			char dv = rut.charAt(rut.length() - 1);

			int m = 0, s = 1;
			for (; rutAux != 0; rutAux /= 10) {
				s = (s + rutAux % 10 * (9 - m++ % 6)) % 11;
			}
			if (dv == (char) ((s != 0) ? (s + 47) : 'K')) {
				validacion = true;
			}
		}

		catch (NumberFormatException numberFormatException) {
		} catch (Exception e) {
			throw e;
		}

		if (!validacion)
			throw new RUNInvalidoException("RUT INVALIDO: " + rut);
	}
}
