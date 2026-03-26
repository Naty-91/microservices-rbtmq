package com.natfern.lab.producer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// scanBasePackages permite que Spring encuentre el Consumer aunque esté en otro paquete
@SpringBootApplication(scanBasePackages = "com.natfern.lab")
public class ProducerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProducerApplication.class, args);
    }
}