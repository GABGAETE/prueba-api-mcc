/*    */ package cl.fonasa.bas.api.model;
/*    */ 
/*    */ import cl.fonasa.bas.api.model.PrestacionEncontrada;
/*    */ import cl.fonasa.bas.api.model.SuperResponse;
/*    */ 
/*    */ public class BuscarPrestacionResponse extends SuperResponse {
/*    */   public PrestacionEncontrada getPrestacion() {
/*  8 */     return this.prestacion;
/*    */   }
/*    */   private PrestacionEncontrada prestacion;
/*    */   public void setPrestacion(PrestacionEncontrada prestacion) {
/* 12 */     this.prestacion = prestacion;
/*    */   }
/*    */ }


/* Location:              C:\Users\pacarrasco\api-multiprestador.war!\WEB-INF\classes\cl\fonasa\bas\api\model\BuscarPrestacionResponse.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */