/*    */ package cl.fonasa.bas.api.model;
/*    */ 
/*    */ import cl.fonasa.bas.api.model.SuperResponse;
/*    */ 
/*    */ public class InicioEncuentoResponse
/*    */   extends SuperResponse {
/*    */   public String getIdEncuentroMedico() {
/*  8 */     return this.idEncuentroMedico;
/*    */   }
/*    */   private String idEncuentroMedico;
/*    */   public void setIdEncuentroMedico(String idEncuentroMedico) {
/* 12 */     this.idEncuentroMedico = idEncuentroMedico;
/*    */   }
/*    */ }


/* Location:              C:\Users\pacarrasco\api-multiprestador.war!\WEB-INF\classes\cl\fonasa\bas\api\model\InicioEncuentoResponse.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */