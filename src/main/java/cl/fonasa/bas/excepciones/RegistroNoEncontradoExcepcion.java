 package cl.fonasa.bas.excepciones;

//@ResponseStatus(HttpStatus.NO_CONTENT)
 public class RegistroNoEncontradoExcepcion
   extends RuntimeException
 {
   private static final long serialVersionUID = 1L;
   
   public RegistroNoEncontradoExcepcion() {}
   
   public RegistroNoEncontradoExcepcion(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
     super(message, cause, enableSuppression, writableStackTrace);
   }
 
   
   public RegistroNoEncontradoExcepcion(String message, Throwable cause) {
     super(message, cause);
   }
 
   
   public RegistroNoEncontradoExcepcion(String message) {
     super(message);
   }
 
   
   public RegistroNoEncontradoExcepcion(Throwable cause) {
     super(cause);
   }
 }

