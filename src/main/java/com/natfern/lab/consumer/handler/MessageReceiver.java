package com.natfern.lab.consumer.handler;

import com.natfern.lab.producer.config.RabbitConfig;
import com.natfern.lab.producer.model.Pedido;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
/**
 * Componente encargado de actuar como CONSUMIDOR de mensajes en RabbitMQ.
 * Simula la "cocina" que recibe y procesa los pedidos enviados por el Producer.
 */
@Component
public class MessageReceiver {

    /**
     * Método que escucha automáticamente los mensajes de la cola definida.
     *
     * @param pedido Objeto recibido desde RabbitMQ (convertido desde JSON)
     */
    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void procesarPedido(Pedido pedido) {

        // Simulación de procesamiento del pedido en el sistema consumidor
        System.out.println("--------------------------------------");
        System.out.println("🍰 NUEVO PEDIDO RECIBIDO EN COCINA:");
        System.out.println("ID Pedido: " + pedido.getIdPedido());
        System.out.println("Cliente: " + pedido.getNombreCliente());
        System.out.println("Producto: " + pedido.getProducto() + " x" + pedido.getCantidad());
        System.out.println("Estado: " + pedido.getEstado());
        System.out.println("--------------------------------------");

        // Aquí se podría añadir lógica real:
        // - Guardar en base de datos
        // - Cambiar estado a "PROCESANDO"
        // - Enviar a otro microservicio
    }
}