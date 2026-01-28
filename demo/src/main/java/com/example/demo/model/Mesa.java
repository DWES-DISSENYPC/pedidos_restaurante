package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter @Getter
@NoArgsConstructor
@AllArgsConstructor
public class Mesa {

    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_mesa;
    private Integer numerMesa;
    private Integer capacidad;
    private Boolean ocupada;

}
