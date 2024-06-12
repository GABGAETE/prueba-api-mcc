 package cl.fonasa.bas.api.model;
 import java.util.ArrayList;
import java.util.List;
 
 /**
 * @author Pedro Carrasco
 * @date 17-08-2021
 */
public class ValorizacionResponse extends SuperResponse {
	 private List<BonoValorizado> bonosValorizados = new ArrayList<>();
   
   public List<BonoValorizado> getBonosValorizados() {
	   return this.bonosValorizados;
   }
   
   public void setBonosValorizados(List<BonoValorizado> bonosValorizados) {
	   this.bonosValorizados = bonosValorizados;
	}
}
