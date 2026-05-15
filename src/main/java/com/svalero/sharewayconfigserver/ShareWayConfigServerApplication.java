package com.svalero.sharewayconfigserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ShareWayConfigServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShareWayConfigServerApplication.class, args);
    }

}