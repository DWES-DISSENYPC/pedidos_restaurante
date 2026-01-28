package com.example.demo.dto;

import java.time.LocalDateTime;

import com.example.demo.model.Estado;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor

public class PedidoDTO {

    private Long id_pedido;

    @NotNull
    private LocalDateTime fecha;

    @NotNull
    private Estado esado;

    private Double total;

}