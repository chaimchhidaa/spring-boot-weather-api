package com.meteoapi.apimeteo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class ApiMeteoApplication {

    private static final Logger log =
            LoggerFactory.getLogger(ApiMeteoApplication.class);


    public static void main(String[] args) {


        SpringApplication.run(ApiMeteoApplication.class, args);
        log.debug("Application démarrage en mode DEBUG");
        log.info("Application démarrage en mode INFO");
    }

}
