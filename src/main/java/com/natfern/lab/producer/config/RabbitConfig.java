package com.natfern.lab.producer.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * Clase de configuración de RabbitMQ.
 * Define los componentes necesarios para la comunicación entre microservicios.
 */
@Configuration
public class RabbitConfig {

    // Nombre de la cola donde se enviarán y recibirán los mensajes
    public static final String QUEUE_NAME = "cola_mensajes_cv";

    /**
     * Bean que permite convertir objetos Java a JSON y viceversa.
     * Es clave para poder enviar objetos (como Pedido) en lugar de texto plano.
     */
    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * Definición de la cola en RabbitMQ.
     * @return cola persistente (true = no se pierde si RabbitMQ se reinicia)
     */
    @Bean
    public Queue queue() {
        return new Queue(QUEUE_NAME, true);
    }
}