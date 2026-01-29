package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.dto.PedidoDTO;
import com.example.demo.model.Pedido;
import com.example.demo.repository.PedidoRepository;

@Service
public class PedidoService {

    private PedidoRepository pedidoRepository;

    public PedidoService ( PedidoRepository pedidoRepository) {

        this.pedidoRepository = pedidoRepository;

    }

    public List<PedidoDTO> obtenerTodos (){

        List<Pedido> pedidos = pedidoRepository.findAll();

        List<PedidoDTO> dtos = new ArrayList<>();

        for ( Pedido p: pedidos ) {

            dtos.add(entityToDto(p));
        }


        return dtos;

    }

    public Optional<PedidoDTO> obtenrpedido(Long id) {

        Optional<Pedido> opt = pedidoRepository.findById(id);

        if (opt.isEmpty()) {
            return Optional.empty();
        }

        PedidoDTO dto = entityToDto(opt.get());

        return Optional.of(dto);
    }
    

    private PedidoDTO entityToDto(Pedido p) {

        return new PedidoDTO(

            p.getId_pedido(),
            p.getFecha(),
            p.getEstado(),
            p.getTotal()

        );


    }

}
