package cl.fonasa.xml.bean;

public class GetNombreSocial {
    private int estado;
    private String glosaEstado;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String sexo;
    private String fechaNacimiento;
    private String codigoEstadoCertificacion;
    private String glosaEstadoCertificacion;
    private String rutCotizante;
    private String nombreCotizante;
    private String direccionPaciente;
    private String glosaComuna;
    private String prevision;
    private String grupoIngreso;
    private String glosa;
    private String codigoCaracterizacion;
    private String fechaDefuncion;
    private String nombreSocial;
    private String generoNoRegistral;

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getGlosaEstado() {
        return glosaEstado;
    }

    public void setGlosaEstado(String glosaEstado) {
        this.glosaEstado = glosaEstado;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCodigoEstadoCertificacion() {
        return codigoEstadoCertificacion;
    }

    public void setCodigoEstadoCertificacion(String codigoEstadoCertificacion) {
        this.codigoEstadoCertificacion = codigoEstadoCertificacion;
    }

    public String getGlosaEstadoCertificacion() {
        return glosaEstadoCertificacion;
    }

    public void setGlosaEstadoCertificacion(String glosaEstadoCertificacion) {
        this.glosaEstadoCertificacion = glosaEstadoCertificacion;
    }

    public String getRutCotizante() {
        return rutCotizante;
    }

    public void setRutCotizante(String rutCotizante) {
        this.rutCotizante = rutCotizante;
    }

    public String getNombreCotizante() {
        return nombreCotizante;
    }

    public void setNombreCotizante(String nombreCotizante) {
        this.nombreCotizante = nombreCotizante;
    }

    public String getDireccionPaciente() {
        return direccionPaciente;
    }

    public void setDireccionPaciente(String direccionPaciente) {
        this.direccionPaciente = direccionPaciente;
    }

    public String getGlosaComuna() {
        return glosaComuna;
    }

    public void setGlosaComuna(String glosaComuna) {
        this.glosaComuna = glosaComuna;
    }

    public String getPrevision() {
        return prevision;
    }

    public void setPrevision(String prevision) {
        this.prevision = prevision;
    }

    public String getGrupoIngreso() {
        return grupoIngreso;
    }

    public void setGrupoIngreso(String grupoIngreso) {
        this.grupoIngreso = grupoIngreso;
    }

    public String getGlosa() {
        return glosa;
    }

    public void setGlosa(String glosa) {
        this.glosa = glosa;
    }

    public String getCodigoCaracterizacion() {
        return codigoCaracterizacion;
    }

    public void setCodigoCaracterizacion(String codigoCaracterizacion) {
        this.codigoCaracterizacion = codigoCaracterizacion;
    }

    public String getFechaDefuncion() {
        return fechaDefuncion;
    }

    public void setFechaDefuncion(String fechaDefuncion) {
        this.fechaDefuncion = fechaDefuncion;
    }

    public String getNombreSocial() {
        return nombreSocial;
    }

    public void setNombreSocial(String nombreSocial) {
        this.nombreSocial = nombreSocial;
    }

    public String getGeneroNoRegistral() {
        return generoNoRegistral;
    }

    public void setGeneroNoRegistral(String generoNoRegistral) {
        this.generoNoRegistral = generoNoRegistral;
    }

    // to String
    @Override
    public String toString() {
        return "GetNombreSocial [apellidoMaterno=" + apellidoMaterno + ", apellidoPaterno=" + apellidoPaterno
                + ", codigoCaracterizacion=" + codigoCaracterizacion + ", codigoEstadoCertificacion="
                + codigoEstadoCertificacion + ", direccionPaciente=" + direccionPaciente + ", estado=" + estado
                + ", fechaDefuncion=" + fechaDefuncion + ", fechaNacimiento=" + fechaNacimiento + ", generoNoRegistral="
                + generoNoRegistral + ", glosa=" + glosa + ", glosaComuna=" + glosaComuna + ", glosaEstado="
                + glosaEstado + ", glosaEstadoCertificacion=" + glosaEstadoCertificacion + ", grupoIngreso="
                + grupoIngreso + ", nombreCotizante=" + nombreCotizante + ", nombreSocial=" + nombreSocial
                + ", nombres="
                + nombres + ", prevision=" + prevision + ", rutCotizante=" + rutCotizante + ", sexo=" + sexo + "]";
    }
}
