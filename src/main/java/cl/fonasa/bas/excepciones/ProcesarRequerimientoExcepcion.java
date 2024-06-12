 package cl.fonasa.bas.excepciones;

//@ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
 public class ProcesarRequerimientoExcepcion
   extends RuntimeException
 {
   private static final long serialVersionUID = 1L;
   
   public ProcesarRequerimientoExcepcion() {}
   
   public ProcesarRequerimientoExcepcion(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
     super(message, cause, enableSuppression, writableStackTrace);
   }
 
   
   public ProcesarRequerimientoExcepcion(String message, Throwable cause) {
     super(message, cause);
   }
 
   
   public ProcesarRequerimientoExcepcion(String message) {
     super(message);
   }
 
   
   public ProcesarRequerimientoExcepcion(Throwable cause) {
     super(cause);
   }
 }

