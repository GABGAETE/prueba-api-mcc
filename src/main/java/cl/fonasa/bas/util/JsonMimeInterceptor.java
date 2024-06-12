/*    */ package cl.fonasa.bas.util;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import org.slf4j.Logger;
/*    */ import org.slf4j.LoggerFactory;
/*    */ import org.springframework.http.HttpHeaders;
/*    */ import org.springframework.http.HttpRequest;
/*    */ import org.springframework.http.client.ClientHttpRequestExecution;
/*    */ import org.springframework.http.client.ClientHttpRequestInterceptor;
/*    */ import org.springframework.http.client.ClientHttpResponse;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JsonMimeInterceptor
/*    */   implements ClientHttpRequestInterceptor
/*    */ {
/* 19 */   private static final Logger log = LoggerFactory.getLogger(cl.fonasa.bas.util.JsonMimeInterceptor.class);
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
/* 25 */     HttpHeaders httpHeaders = request.getHeaders();
/*    */     
/* 27 */     for (Map.Entry<String, List<String>> entry : (Iterable<Map.Entry<String, List<String>>>)httpHeaders.entrySet()) {
/* 28 */       List<String> values = entry.getValue();
/* 29 */       for (String value : values) {
/* 30 */         if (value != null) {
/* 31 */           log.debug((String)entry.getKey() + " : " + value);
/*    */         }
/*    */       } 
/*    */     } 
/*    */     
/* 36 */     log.debug(request.getURI().getRawPath());
/* 37 */     log.debug(request.getMethod().name());
/* 38 */     log.debug(new String(body));
/* 39 */     log.debug(execution.toString());
/*    */     
/* 41 */     log.debug("antes de execution.execute(request, body)");
/*    */ 
/*    */     
/* 44 */     ClientHttpResponse clientHttpResponse = execution.execute(request, body);
/* 45 */     log.debug("despuest de execution.execute(request, body)");
/* 46 */     return clientHttpResponse;
/*    */   }
/*    */ }
