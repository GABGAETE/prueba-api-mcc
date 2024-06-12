/*    */ package cl.fonasa.bas.api.model;
/*    */ 
/*    */ import cl.fonasa.bas.api.model.SuperRequest;
/*    */ 
/*    */ public class BuscarPrestacionRequest
/*    */   extends SuperRequest {
/*    */   public String getCodigoPrestacion() {
/*  8 */     return this.codigoPrestacion;
/*    */   }
/*    */   private String codigoPrestacion;
/*    */   public void setCodigoPrestacion(String codigoPrestacion) {
/* 12 */     this.codigoPrestacion = codigoPrestacion;
/*    */   }
/*    */ }


/* Location:              C:\Users\pacarrasco\api-multiprestador.war!\WEB-INF\classes\cl\fonasa\bas\api\model\BuscarPrestacionRequest.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */