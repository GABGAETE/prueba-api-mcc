/*    */ package cl.fonasa.bas.api.model;
/*    */ 
/*    */ import cl.fonasa.bas.api.model.Prestacion;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class Prestaciones {
/*  8 */   private List<Prestacion> prestacion = new ArrayList<>();
/*    */   
/*    */   public List<Prestacion> getPrestacion() {
/* 11 */     return this.prestacion;
/*    */   }
/*    */   
/*    */   public void setPrestacion(List<Prestacion> prestacion) {
/* 15 */     this.prestacion = prestacion;
/*    */   }
/*    */ }


/* Location:              C:\Users\pacarrasco\api-multiprestador.war!\WEB-INF\classes\cl\fonasa\bas\api\model\Prestaciones.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */