 package cl.fonasa.xml.bean;
 
 import com.fasterxml.jackson.annotation.JsonProperty;
 
 
 public class Arancel
 {
   public String toString() {
/*   9 */     return "Arancel [CodPrestacion=" + this.CodPrestacion + ", GloPrestacion=" + this.GloPrestacion + ", MonNivel1=" + this.MonNivel1 + ", Copago1=" + this.Copago1 + ", MonNivel2=" + this.MonNivel2 + ", Copago2=" + this.Copago2 + ", MonNivel3=" + this.MonNivel3 + ", Copago3=" + this.Copago3 + "]";
   }
 
 
   
   @JsonProperty("CodPrestacion")
   private String CodPrestacion;
   
   @JsonProperty("GloPrestacion")
   private String GloPrestacion;
   
   @JsonProperty("MonNivel1")
   private String MonNivel1;
   
   @JsonProperty("Copago1")
   private String Copago1;
   
   @JsonProperty("MonNivel2")
   private String MonNivel2;
   
   @JsonProperty("Copago2")
   private String Copago2;
   
   @JsonProperty("MonNivel3")
   private String MonNivel3;
   
   @JsonProperty("Copago3")
   private String Copago3;
 
   
   public String getCodPrestacion() {
/*  40 */     return this.CodPrestacion;
   }
   
   public void setCodPrestacion(String codPrestacion) {
/*  44 */     this.CodPrestacion = codPrestacion;
   }
   
   public String getGloPrestacion() {
/*  48 */     return this.GloPrestacion;
   }
   
   public void setGloPrestacion(String gloPrestacion) {
/*  52 */     this.GloPrestacion = gloPrestacion;
   }
   
   public String getMonNivel1() {
/*  56 */     return this.MonNivel1;
   }
   
   public void setMonNivel1(String monNivel1) {
/*  60 */     this.MonNivel1 = monNivel1;
   }
   
   public String getCopago1() {
/*  64 */     return this.Copago1;
   }
   
   public void setCopago1(String copago1) {
/*  68 */     this.Copago1 = copago1;
   }
   
   public String getMonNivel2() {
/*  72 */     return this.MonNivel2;
   }
   
   public void setMonNivel2(String monNivel2) {
/*  76 */     this.MonNivel2 = monNivel2;
   }
   
   public String getCopago2() {
/*  80 */     return this.Copago2;
   }
   
   public void setCopago2(String copago2) {
/*  84 */     this.Copago2 = copago2;
   }
   
   public String getMonNivel3() {
/*  88 */     return this.MonNivel3;
   }
   
   public void setMonNivel3(String monNivel3) {
/*  92 */     this.MonNivel3 = monNivel3;
   }
   
   public String getCopago3() {
/*  96 */     return this.Copago3;
   }
   
   public void setCopago3(String copago3) {
     this.Copago3 = copago3;
   }
 }

