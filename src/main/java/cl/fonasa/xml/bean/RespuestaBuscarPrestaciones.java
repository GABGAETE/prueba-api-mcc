/*    */ package cl.fonasa.xml.bean;
/*    */ 
/*    */ import cl.fonasa.xml.bean.Arancel;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class RespuestaBuscarPrestaciones
/*    */ {
/*    */   public String toString() {
/* 10 */     return "RespuestaBuscarPrestaciones [estado=" + this.estado + ", mensaje=" + this.mensaje + ", datos=" + this.datos + "]";
/*    */   }
/*    */ 
/*    */   
/*    */   private String estado;
/*    */   private String mensaje;
/* 16 */   private List<Arancel> datos = new ArrayList<>();
/*    */   
/*    */   public List<Arancel> getDatos() {
/* 19 */     return this.datos;
/*    */   }
/*    */   
/*    */   public void setDatos(List<Arancel> datos) {
/* 23 */     this.datos = datos;
/*    */   }
/*    */   
/*    */   public String getEstado() {
/* 27 */     return this.estado;
/*    */   }
/*    */   
/*    */   public void setEstado(String estado) {
/* 31 */     this.estado = estado;
/*    */   }
/*    */   
/*    */   public String getMensaje() {
/* 35 */     return this.mensaje;
/*    */   }
/*    */   
/*    */   public void setMensaje(String mensaje) {
/* 39 */     this.mensaje = mensaje;
/*    */   }
/*    */ }


/* Location:              C:\Users\pacarrasco\api-multiprestador.war!\WEB-INF\classes\cl\fonasa\xml\bean\RespuestaBuscarPrestaciones.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */