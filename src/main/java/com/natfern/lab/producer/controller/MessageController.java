package com.natfern.lab.producer.controller;

import com.natfern.lab.producer.config.RabbitConfig;
import com.natfern.lab.producer.model.Pedido;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST que actúa como punto de entrada para crear pedidos.
 * Envía los pedidos a RabbitMQ para ser procesados de forma asíncrona.
 */
@RestController
@RequestMapping("/api/v1")
public class MessageController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    /**
     * Endpoint que recibe una lista de pedidos y los envía a la cola.
     * @param pedidos Lista de pedidos en formato JSON
     * @return mensaje de confirmación
     */
    @PostMapping("/pedidos/lista")
    public String crearVariosPedidos(@RequestBody List<Pedido> pedidos) {

        // Itera sobre cada pedido recibido
        pedidos.forEach(pedido -> {

            // Se asigna un estado inicial antes de enviarlo
            pedido.setEstado("RECIBIDO");

            // Envío del pedido a la cola RabbitMQ
            rabbitTemplate.convertAndSend(RabbitConfig.QUEUE_NAME, pedido);
        });

        return "Se han procesado " + pedidos.size() + " pedidos correctamente.";
    }
}