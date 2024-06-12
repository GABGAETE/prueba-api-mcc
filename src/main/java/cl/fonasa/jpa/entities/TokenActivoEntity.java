/*    */ package cl.fonasa.jpa.entities;
/*    */ 
/*    */ import java.util.Date;
/*    */ import javax.persistence.Column;
/*    */ import javax.persistence.Entity;
/*    */ import javax.persistence.Id;
/*    */ import javax.persistence.Temporal;
/*    */ import javax.persistence.TemporalType;
/*    */ 
/*    */ @Entity(name = "tb_token_encuentro")
/*    */ public class TokenActivoEntity
/*    */ {
/*    */   @Id
/*    */   @Column(name = "token")
/*    */   private String token;
/*    */   private String encuentro;
/*    */   @Column(name = "creacion")
/*    */   @Temporal(TemporalType.TIMESTAMP)
/*    */   private Date creacion;
/*    */   
/*    */   public Date getCreacion() {
/* 22 */     return this.creacion;
/*    */   }
/*    */   
/*    */   public void setCreacion(Date creacion) {
/* 26 */     this.creacion = creacion;
/*    */   }
/*    */   
/*    */   public String getToken() {
/* 30 */     return this.token;
/*    */   }
/*    */   
/*    */   public void setToken(String token) {
/* 34 */     this.token = token;
/*    */   }
/*    */   
/*    */   public String getEncuentro() {
/* 38 */     return this.encuentro;
/*    */   }
/*    */   
/*    */   public void setEncuentro(String encuentro) {
/* 42 */     this.encuentro = encuentro;
/*    */   }
/*    */ }


/* Location:              C:\Users\pacarrasco\api-multiprestador.war!\WEB-INF\classes\cl\fonasa\bas\model\TokenActivoEntity.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */