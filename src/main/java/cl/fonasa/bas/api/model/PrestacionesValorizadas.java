/*    */ package cl.fonasa.bas.api.model;
/*    */ 
/*    */ import cl.fonasa.bas.api.model.PrestacionValorizada;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class PrestacionesValorizadas {
/*  8 */   private List<PrestacionValorizada> prestacion = new ArrayList<>();
/*    */   
/*    */   public List<PrestacionValorizada> getPrestacion() {
/* 11 */     return this.prestacion;
/*    */   }
/*    */   
/*    */   public void setPrestacion(List<PrestacionValorizada> prestacion) {
/* 15 */     this.prestacion = prestacion;
/*    */   }
/*    */ }


/* Location:              C:\Users\pacarrasco\api-multiprestador.war!\WEB-INF\classes\cl\fonasa\bas\api\model\PrestacionesValorizadas.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */