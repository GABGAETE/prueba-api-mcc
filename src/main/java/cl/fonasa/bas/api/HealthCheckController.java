package cl.fonasa.bas.api;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class HealthCheckController {

//     cl.fonasa.deploy.env=SQA
// cl.fonasa.deploy.version=1.0.0

    @Value("${cl.fonasa.deploy.env}")
    private String deployEnv;

    @Value("${cl.fonasa.deploy.version}")
    private String deployVersion;

    @Autowired
    Environment environment;

    private static final Logger log = LoggerFactory.getLogger(HealthCheckController.class);

    public HealthCheckController() {
        log.info("------------------------------------------------------------------------");
        log.info("HealthCheckController created");
       
        log.info("------------------------------------------------------------------------");

    }

    
    @GetMapping({ "/health-check" })
    public Map<String, Object> healthCheck() {
        Map<String, Object> response = new HashMap<>();

        response.put("deployEnv", deployEnv);
        response.put("deployVersion", deployVersion);
        
        Date timestamp = new Date();
        response.put("timestamp", timestamp);


        return response;
        
    }
    

    
}
