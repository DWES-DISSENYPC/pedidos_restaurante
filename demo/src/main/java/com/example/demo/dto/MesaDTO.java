package com.example.demo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter @Getter
@NoArgsConstructor
@AllArgsConstructor
public class MesaDTO {

    private Long id_mesa;

    @NotNull
    private Integer numerMesa;

    @NotNull
    private Integer capacidad;

    @NotNull
    private Boolean ocupada;

}
