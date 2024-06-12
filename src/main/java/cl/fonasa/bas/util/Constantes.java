
package cl.fonasa.bas.util;

public class Constantes {
	public static final String HEADER = "Authorization";
	public static final String AUTHORITIES = "authorities";
	public static final String BEARER = "Bearer ";
	public static final String ID_COMPONENTE = "AUTH-BACKEND";
	public static final String API_TOKEN = "/api/oauth/token";
	public static final String API_USER = "/oauth/user";
	public static final String FORMATO_FECHA_REGISTRO_TOKEN = "dd-MM-yyyy HH:mm:ss";
	public static final int CE_INICIO_ENCUENTRO = 1;
	public static final int CE_ASOCIAR_BENEFICIARIO = 2;
	public static final int CE_ANADE_PRESTACION = 3;
	public static final int C_VALORIZA_CUENTA = 4;
	public static final int CE_CONFIRMA_PAGO = 5;
	public static final int C_USUARIO_NOTIFICADO = 6;
	public static final int C_PAGO_ANULADO = 7;
	public static final int C_PAGO_DEVUELTO = 8;
	public static final String[] GLOSAS_ESTADOS = new String[] { 
			"S/E", 
			"INICIO_ENCUENTRO", 
			"BENEFICIARIO_ASOCIADO",
			"BUSCA_PRESTACION", 
			"VALORIZADO", 
			"COPAGO_RECEPCIONADO", 
			"CONFIRMA_ATENCION", 
			"ANULADO", 
			"DEVUELTO",
			"VALIDACION_CEDULA" };
	public static final int ERROR_CODE_ENCUENTRO_NO_EXISTE = 400;
	public static final int ERROR_CODE_NEGOCIO = 406;
	public static final int ERROR_CODE_SERVIDOR = 500;
	public static final String CERO = "0";
	public static final String NOMBRE_CANAL = "APIMP";
	
	public static final short CODIGO_ANULACION = 1;
	public static final short CODIGO_DEVOLUCION = 2;
}
