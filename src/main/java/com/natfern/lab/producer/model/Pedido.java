package com.natfern.lab.producer.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

/**
 * Modelo de datos que representa un Pedido.
 * Implementa Serializable para permitir su envío a través de la red (RabbitMQ).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido implements Serializable {

    private String idPedido;       // Identificador único del pedido
    private String nombreCliente; // Nombre del cliente
    private String producto;      // Producto solicitado (ej: "Tarta de Chocolate")
    private Integer cantidad;     // Cantidad del producto
    private String estado;        // Estado del pedido (RECIBIDO, PROCESANDO, etc.)
}