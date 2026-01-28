package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;

public class LineaPedidoDTO {

    private Long id;

    @NotNull
    private Integer cantidad;

    @NotNull
    private Double precio;

    @NotNull
    private PedidoDTO pedido;

    @NotNull
    private ProductoDTO producto;

}
