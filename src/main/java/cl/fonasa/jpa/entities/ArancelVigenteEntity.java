package cl.fonasa.jpa.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name = "tb_arancel_mle")
@Entity
public class ArancelVigenteEntity {

	@Id
	@Column(name = "ID_REGISTRO")
	private String registro;
	@Column(name = "VC_CODIGO_PRESTACION")
	private String codigo_prestacion;
	@Column(name = "VC_PABELLON")
	private String pabellon;
	@Column(name = "VC_DESC_CORTA")
	private String desc_corta;
	@Column(name = "VC_DESC_LARGA")
	private String desc_larga;
	@Column(name = "VC_SECUENCIA")
	private String secuencia;
	@Column(name = "VC_GRUPO")
	private String grupo;
	@Column(name = "VC_SUB_GRUPO")
	private String sub_grupo;
	@Column(name = "VC_PRESTACION")
	private String prestacion;
	@Column(name = "VC_CORRELATIVO")
	private String correlativo;
	@Column(name = "NU_TITULO")
	private Integer titulo;
	@Column(name = "NU_VAL_ANES_TOTAL_N1")
	private Integer val_anes_total_n1;
	@Column(name = "NU_VAL_ANES_BENE_N1")
	private Integer val_anes_bene_n1;
	@Column(name = "NU_VAL_ANES_TOTAL_N2")
	private Integer val_anes_total_n2;
	@Column(name = "NU_VAL_ANES_BENE_N2")
	private Integer val_anes_bene_n2;
	@Column(name = "NU_VAL_ANES_TOTAL_N3")
	private Integer val_anes_total_n3;
	@Column(name = "NU_VAL_ANES_BENE_N3")
	private Integer val_anes_bene_n3;
	@Column(name = "NU_EQUIPO")
	private Integer equipo;
	@Column(name = "NU_HONO_QUIRUR_TOT_N1")
	private Integer val_hono_quirur_tot_n1;
	@Column(name = "NU_HONO_QUIRUR_BEN_N1")
	private Integer val_hono_quirur_ben_n1;
	@Column(name = "NU_HONO_QUIRUR_TOT_N2")
	private Integer val_hono_quirur_tot_n2;
	@Column(name = "NU_HONO_QUIRUR_BEN_N2")
	private Integer val_hono_quirur_ben_n2;
	@Column(name = "NU_HONO_QUIRUR_TOT_N3")
	private Integer val_hono_quirur_tot_n3;
	@Column(name = "NU_HONO_QUIRUR_BEN_N3")
	private Integer val_hono_quirur_ben_n3;
	@Column(name = "NU_VAL_CIRUJANO1_N1")
	private Integer val_cirujano1_n1;
	@Column(name = "NU_VAL_CIRUJANO1_N2")
	private Integer val_cirujano1_n2;
	@Column(name = "NU_VAL_CIRUJANO1_N3")
	private Integer val_cirujano1_n3;
	@Column(name = "NU_VAL_CIRUJANO2_N1")
	private Integer val_cirujano2_n1;
	@Column(name = "NU_VAL_CIRUJANO2_N2")
	private Integer val_cirujano2_n2;
	@Column(name = "NU_VAL_CIRUJANO2_N3")
	private Integer val_cirujano2_n3;
	@Column(name = "NU_VAL_CIRUJANO3_N1")
	private Integer val_cirujano3_n1;
	@Column(name = "NU_VAL_CIRUJANO3_N2")
	private Integer val_cirujano3_n2;
	@Column(name = "NU_VAL_CIRUJANO3_N3")
	private Integer val_cirujano3_n3;
	@Column(name = "NU_VAL_CIRUJANO4_N1")
	private Integer val_cirujano4_n1;
	@Column(name = "NU_VAL_CIRUJANO4_N2")
	private Integer val_cirujano4_n2;
	@Column(name = "NU_VAL_CIRUJANO4_N3")
	private Integer val_cirujano4_n3;

	public String getRegistro() {
		return registro;
	}

	public void setRegistro(String registro) {
		this.registro = registro;
	}

	public String getCodigo_prestacion() {
		return codigo_prestacion;
	}

	public void setCodigo_prestacion(String codigo_prestacion) {
		this.codigo_prestacion = codigo_prestacion;
	}

	public String getPabellon() {
		return pabellon;
	}

	public void setPabellon(String pabellon) {
		this.pabellon = pabellon;
	}

	public String getDesc_corta() {
		return desc_corta;
	}

	public void setDesc_corta(String desc_corta) {
		this.desc_corta = desc_corta;
	}

	public String getDesc_larga() {
		return desc_larga;
	}

	public void setDesc_larga(String desc_larga) {
		this.desc_larga = desc_larga;
	}

	public String getSecuencia() {
		return secuencia;
	}

	public void setSecuencia(String secuencia) {
		this.secuencia = secuencia;
	}

	public String getGrupo() {
		return grupo;
	}

	public void setGrupo(String grupo) {
		this.grupo = grupo;
	}

	public String getSub_grupo() {
		return sub_grupo;
	}

	public void setSub_grupo(String sub_grupo) {
		this.sub_grupo = sub_grupo;
	}

	public String getPrestacion() {
		return prestacion;
	}

	public void setPrestacion(String prestacion) {
		this.prestacion = prestacion;
	}

	public String getCorrelativo() {
		return correlativo;
	}

	public void setCorrelativo(String correlativo) {
		this.correlativo = correlativo;
	}

	public Integer getTitulo() {
		return titulo;
	}

	public void setTitulo(Integer titulo) {
		this.titulo = titulo;
	}

	public Integer getVal_anes_total_n1() {
		return val_anes_total_n1;
	}

	public void setVal_anes_total_n1(Integer val_anes_total_n1) {
		this.val_anes_total_n1 = val_anes_total_n1;
	}

	public Integer getVal_anes_bene_n1() {
		return val_anes_bene_n1;
	}

	public void setVal_anes_bene_n1(Integer val_anes_bene_n1) {
		this.val_anes_bene_n1 = val_anes_bene_n1;
	}

	public Integer getVal_anes_total_n2() {
		return val_anes_total_n2;
	}

	public void setVal_anes_total_n2(Integer val_anes_total_n2) {
		this.val_anes_total_n2 = val_anes_total_n2;
	}

	public Integer getVal_anes_bene_n2() {
		return val_anes_bene_n2;
	}

	public void setVal_anes_bene_n2(Integer val_anes_bene_n2) {
		this.val_anes_bene_n2 = val_anes_bene_n2;
	}

	public Integer getVal_anes_total_n3() {
		return val_anes_total_n3;
	}

	public void setVal_anes_total_n3(Integer val_anes_total_n3) {
		this.val_anes_total_n3 = val_anes_total_n3;
	}

	public Integer getVal_anes_bene_n3() {
		return val_anes_bene_n3;
	}

	public void setVal_anes_bene_n3(Integer val_anes_bene_n3) {
		this.val_anes_bene_n3 = val_anes_bene_n3;
	}

	public Integer getEquipo() {
		return equipo;
	}

	public void setEquipo(Integer equipo) {
		this.equipo = equipo;
	}

	public Integer getVal_hono_quirur_tot_n1() {
		return val_hono_quirur_tot_n1;
	}

	public void setVal_hono_quirur_tot_n1(Integer val_hono_quirur_tot_n1) {
		this.val_hono_quirur_tot_n1 = val_hono_quirur_tot_n1;
	}

	public Integer getVal_hono_quirur_ben_n1() {
		return val_hono_quirur_ben_n1;
	}

	public void setVal_hono_quirur_ben_n1(Integer val_hono_quirur_ben_n1) {
		this.val_hono_quirur_ben_n1 = val_hono_quirur_ben_n1;
	}

	public Integer getVal_hono_quirur_tot_n2() {
		return val_hono_quirur_tot_n2;
	}

	public void setVal_hono_quirur_tot_n2(Integer val_hono_quirur_tot_n2) {
		this.val_hono_quirur_tot_n2 = val_hono_quirur_tot_n2;
	}

	public Integer getVal_hono_quirur_ben_n2() {
		return val_hono_quirur_ben_n2;
	}

	public void setVal_hono_quirur_ben_n2(Integer val_hono_quirur_ben_n2) {
		this.val_hono_quirur_ben_n2 = val_hono_quirur_ben_n2;
	}

	public Integer getVal_hono_quirur_tot_n3() {
		return val_hono_quirur_tot_n3;
	}

	public void setVal_hono_quirur_tot_n3(Integer val_hono_quirur_tot_n3) {
		this.val_hono_quirur_tot_n3 = val_hono_quirur_tot_n3;
	}

	public Integer getVal_hono_quirur_ben_n3() {
		return val_hono_quirur_ben_n3;
	}

	public void setVal_hono_quirur_ben_n3(Integer val_hono_quirur_ben_n3) {
		this.val_hono_quirur_ben_n3 = val_hono_quirur_ben_n3;
	}

	public Integer getVal_cirujano1_n1() {
		return val_cirujano1_n1;
	}

	public void setVal_cirujano1_n1(Integer val_cirujano1_n1) {
		this.val_cirujano1_n1 = val_cirujano1_n1;
	}

	public Integer getVal_cirujano1_n2() {
		return val_cirujano1_n2;
	}

	public void setVal_cirujano1_n2(Integer val_cirujano1_n2) {
		this.val_cirujano1_n2 = val_cirujano1_n2;
	}

	public Integer getVal_cirujano1_n3() {
		return val_cirujano1_n3;
	}

	public void setVal_cirujano1_n3(Integer val_cirujano1_n3) {
		this.val_cirujano1_n3 = val_cirujano1_n3;
	}

	public Integer getVal_cirujano2_n1() {
		return val_cirujano2_n1;
	}

	public void setVal_cirujano2_n1(Integer val_cirujano2_n1) {
		this.val_cirujano2_n1 = val_cirujano2_n1;
	}

	public Integer getVal_cirujano2_n2() {
		return val_cirujano2_n2;
	}

	public void setVal_cirujano2_n2(Integer val_cirujano2_n2) {
		this.val_cirujano2_n2 = val_cirujano2_n2;
	}

	public Integer getVal_cirujano2_n3() {
		return val_cirujano2_n3;
	}

	public void setVal_cirujano2_n3(Integer val_cirujano2_n3) {
		this.val_cirujano2_n3 = val_cirujano2_n3;
	}

	public Integer getVal_cirujano3_n1() {
		return val_cirujano3_n1;
	}

	public void setVal_cirujano3_n1(Integer val_cirujano3_n1) {
		this.val_cirujano3_n1 = val_cirujano3_n1;
	}

	public Integer getVal_cirujano3_n2() {
		return val_cirujano3_n2;
	}

	public void setVal_cirujano3_n2(Integer val_cirujano3_n2) {
		this.val_cirujano3_n2 = val_cirujano3_n2;
	}

	public Integer getVal_cirujano3_n3() {
		return val_cirujano3_n3;
	}

	public void setVal_cirujano3_n3(Integer val_cirujano3_n3) {
		this.val_cirujano3_n3 = val_cirujano3_n3;
	}

	public Integer getVal_cirujano4_n1() {
		return val_cirujano4_n1;
	}

	public void setVal_cirujano4_n1(Integer val_cirujano4_n1) {
		this.val_cirujano4_n1 = val_cirujano4_n1;
	}

	public Integer getVal_cirujano4_n2() {
		return val_cirujano4_n2;
	}

	public void setVal_cirujano4_n2(Integer val_cirujano4_n2) {
		this.val_cirujano4_n2 = val_cirujano4_n2;
	}

	public Integer getVal_cirujano4_n3() {
		return val_cirujano4_n3;
	}

	public void setVal_cirujano4_n3(Integer val_cirujano4_n3) {
		this.val_cirujano4_n3 = val_cirujano4_n3;
	}

	@Override
	public String toString() {
		return "ArancelVigenteEntity [codigo_prestacion=" + codigo_prestacion + ", desc_corta=" + desc_corta
				+ ", desc_larga=" + desc_larga + "]";
	}

}
