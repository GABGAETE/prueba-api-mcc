package cl.fonasa.bas.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class CadenasHelper {

	public static String hoy_yyyyMMdd_HHmmss() {
		DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date today = Calendar.getInstance().getTime();
		String reportDate = df.format(today);
		return reportDate;
	}
	
	public static String hoy_yyyyMMdd() {
		DateFormat df = new SimpleDateFormat("yyyyMMdd");
		Date today = Calendar.getInstance().getTime();
		String reportDate = df.format(today);
		return reportDate;
	}
	
	public static String normalizaRutSonda(String rut) {
		String[] rutSalida = rut.split("-");
		return "" + Integer.valueOf(rutSalida[0]) + "-" + rutSalida[1];
	}

}
