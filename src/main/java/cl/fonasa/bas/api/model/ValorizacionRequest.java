/*    */ package cl.fonasa.bas.api.model;
/*    */ 
/*    */ import cl.fonasa.bas.api.model.Prestaciones;
/*    */ import cl.fonasa.bas.api.model.SuperRequest;
/*    */ 
/*    */ public class ValorizacionRequest extends SuperRequest {
/*  7 */   private Prestaciones prestaciones = new Prestaciones(); private String fechaEmision;
/*    */   
/*    */   public String getFechaEmision() {
/* 10 */     return this.fechaEmision;
/*    */   }
/*    */   
/*    */   public void setFechaEmision(String fechaEmision) {
/* 14 */     this.fechaEmision = fechaEmision;
/*    */   }
/*    */   
/*    */   public Prestaciones getPrestaciones() {
/* 18 */     return this.prestaciones;
/*    */   }
/*    */   
/*    */   public void setPrestaciones(Prestaciones prestaciones) {
/* 22 */     this.prestaciones = prestaciones;
/*    */   }
/*    */ }


/* Location:              C:\Users\pacarrasco\api-multiprestador.war!\WEB-INF\classes\cl\fonasa\bas\api\model\ValorizacionRequest.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */