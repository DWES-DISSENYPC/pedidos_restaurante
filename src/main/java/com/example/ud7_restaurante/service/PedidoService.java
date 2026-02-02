package com.example.ud7_restaurante.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.ud7_restaurante.dto.PedidoDTO;
import com.example.ud7_restaurante.exception.RecursoNoEncontradoException;
import com.example.ud7_restaurante.model.Mesa;
import com.example.ud7_restaurante.model.Pedido;
import com.example.ud7_restaurante.repository.MesaRepository;
import com.example.ud7_restaurante.repository.PedidoRepository;

@Service
public class PedidoService {

    private PedidoRepository pedidoRepository;
    private MesaRepository mesaRepository;

    public PedidoService(PedidoRepository pedidoRepository, MesaRepository mesaRepository){
        this.pedidoRepository = pedidoRepository;
        this.mesaRepository = mesaRepository;
    }

    public List<PedidoDTO> obtenerPedidos(Double precio){
        List<Pedido> pedidos;
        if(precio == null)
            pedidos = pedidoRepository.findAll();
        else
            pedidos = pedidoRepository.findByTotalLessThan(precio);
        
        List<PedidoDTO> listaDTO = new ArrayList<>();

        for(Pedido p : pedidos)
            listaDTO.add(entityToDto(p));

        return listaDTO;
    }

    public PedidoDTO obtenerPedido(Long id){
        Optional<Pedido> opt = pedidoRepository.findById(id);

        if(opt.isEmpty())
            throw new RecursoNoEncontradoException("No se encuentra el pedido con id: " + id);

        Pedido pedido = opt.get();
        return entityToDto(pedido);
    }

    public PedidoDTO añadirPedido(PedidoDTO dto){
        dto.setFecha(LocalDateTime.now());
        Pedido pedido = pedidoRepository.save(dtoToEntity(dto));
        return entityToDto(pedido);        
    }

    public PedidoDTO modificar(PedidoDTO dto) {
        if (!pedidoRepository.existsById(dto.getId())) throw new RecursoNoEncontradoException("No existe el producto que uieres modificar") ;

        Pedido p = dtoToEntity(dto);
        Pedido modificado = pedidoRepository.save(p);
        PedidoDTO dtoguardado = entityToDto(modificado);
        return dtoguardado;

    }

    public PedidoDTO entityToDto(Pedido pedido){
        return new PedidoDTO
        (
            pedido.getId(),
            pedido.getFecha(),
            pedido.getEstado(),
            pedido.getTotal(),
            pedido.getMesa()==null ? null : pedido.getMesa().getId()
        );
    }

    public Pedido dtoToEntity(PedidoDTO dto){
        Optional<Mesa> optMesa = mesaRepository.findById(dto.getIdMesa());
        Mesa mesa = null;
        if(optMesa.isPresent()) mesa = optMesa.get();
        
        return new Pedido
        (
            dto.getId(),
            dto.getFecha(),
            dto.getEstado(),
            dto.getTotal(),
            mesa
        );
    }
}
