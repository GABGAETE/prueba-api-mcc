 package cl.fonasa.bas.api.model;
 
 import java.util.Date;
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 public class SuperResponse
 {
   public static final int ESTADO_TRANSACCION_EXITOSA = 200;
   public static final int ESTADO_REGISTRO_CREADO = 201;
   public static final int ESTADO_REGISTROS_NO_ENCONTRADOS = 204;
   public static final int ESTADO_ERROR_INTERNO = 406;
   public static final int ESTADO_ERROR_VALIDACION = 409;
   public static final int ESTADO_ERROR_BACKEND = 500;
   private int estadoCodigo = 200;
   private String estadoGlosa = "Exito";
   private Date estadoTimestamp = new Date();
 
   
   public int getEstadoCodigo() {
     return this.estadoCodigo;
   }
   
   public void setEstadoCodigo(int estadoCodigo) {
     this.estadoCodigo = estadoCodigo;
   }
   
   public String getEstadoGlosa() {
     return this.estadoGlosa;
   }
   
   public void setEstadoGlosa(String estadoGlosa) {
     this.estadoGlosa = estadoGlosa;
   }
   
   public Date getEstadoTimestamp() {
     return this.estadoTimestamp;
   }
   
   public void setEstadoTimestamp(Date estadoTimestamp) {
     this.estadoTimestamp = estadoTimestamp;
   }
 }

