package com.example.ud7_restaurante.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter  @Setter
@NoArgsConstructor
@AllArgsConstructor
public class LineaPedidoDTO {

    private Long id;
    private Integer cantidad;
    private Long idProducto;
    private Long idPedido;
}
