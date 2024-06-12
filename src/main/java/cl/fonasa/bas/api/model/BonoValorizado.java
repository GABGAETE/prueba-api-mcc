package cl.fonasa.bas.api.model;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * modelo de respuesta aplicado para valorizar y luego emitir un bono creado.
 * 
 * @author Pedro Carrasco
 *
 */
public class BonoValorizado {

	private String folio;
	private String fechaEmision;
	private String recargo;
	private String runTitular;
	private String runBeneficiario;
	private String rutPrestador;
	private long nivel;
	private long montoTotal;
	private long montoBonificado;
	private long montoCopago;
	private long montoPrestamo;
	private List<PrestacionValorizada> prestacionesValorizadas = new ArrayList<>();

	public String getFolio() {
		return folio;
	}

	public void setFolio(String folio) {
		this.folio = folio;
	}

	public String getFechaEmision() {
		return fechaEmision;
	}

	public void setFechaEmision(String fechaEmision) {
		this.fechaEmision = fechaEmision;
	}

	public String getRecargo() {
		return recargo;
	}

	public void setRecargo(String recargo) {
		this.recargo = recargo;
	}

	public String getRunTitular() {
		return runTitular;
	}

	public void setRunTitular(String runTitular) {
		this.runTitular = runTitular;
	}

	public String getRunBeneficiario() {
		return runBeneficiario;
	}

	public void setRunBeneficiario(String runBeneficiario) {
		this.runBeneficiario = runBeneficiario;
	}

	public String getRutPrestador() {
		return rutPrestador;
	}

	public void setRutPrestador(String rutPrestador) {
		this.rutPrestador = rutPrestador;
	}

	public long getNivel() {
		return nivel;
	}

	public void setNivel(long nivel) {
		this.nivel = nivel;
	}

	public long getMontoTotal() {
		return montoTotal;
	}

	public void setMontoTotal(long montoTotal) {
		this.montoTotal = montoTotal;
	}

	public long getMontoBonificado() {
		return montoBonificado;
	}

	public void setMontoBonificado(long montoBonificado) {
		this.montoBonificado = montoBonificado;
	}

	public long getMontoCopago() {
		return montoCopago;
	}

	public void setMontoCopago(long montoCopago) {
		this.montoCopago = montoCopago;
	}

	public long getMontoPrestamo() {
		return montoPrestamo;
	}

	public void setMontoPrestamo(long montoPrestamo) {
		this.montoPrestamo = montoPrestamo;
	}

	public List<PrestacionValorizada> getPrestacionesValorizadas() {
		return prestacionesValorizadas;
	}

	public void setPrestacionesValorizadas(List<PrestacionValorizada> prestacionesValorizadas) {
		this.prestacionesValorizadas = prestacionesValorizadas;
	}

}
