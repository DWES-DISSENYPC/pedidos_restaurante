package com.example.ud7_restaurante.dto;

import java.time.LocalDateTime;

import com.example.ud7_restaurante.model.Estado;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter  @Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {
    
    private Long id;
    private LocalDateTime fecha;
    private Estado estado;
    @NotNull(message = "No se ")
    private Double total;

    private Long idMesa;
}
