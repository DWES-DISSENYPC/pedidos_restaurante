package com.example.ud7_restaurante.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ud7_restaurante.dto.LineaPedidoDTO;
import com.example.ud7_restaurante.model.LineaPedido;
import com.example.ud7_restaurante.repository.LineaPedidoRepository;

@Service
public class LineaPedidoService {

    private LineaPedidoRepository lineaPedidoRepository;

    public LineaPedidoService(LineaPedidoRepository lineaPedidoRepository){
        this.lineaPedidoRepository = lineaPedidoRepository;
    }

    public List<LineaPedidoDTO> obtenerLineasPedido(Long idPedido){
        List<LineaPedido> listaLineas = lineaPedidoRepository.findByPedidoId(idPedido);
        List<LineaPedidoDTO> listaDTO = new ArrayList<>();
        for(LineaPedido lp : listaLineas){
            listaDTO.add(entityToDTO(lp));
        }
        return listaDTO;
    }

    public LineaPedidoDTO entityToDTO(LineaPedido lp){
        return new LineaPedidoDTO
        (
            lp.getId(),
            lp.getCantidad(),
            lp.getProducto() == null ? null : lp.getProducto().getId(),
            lp.getPedido() == null ? null : lp.getPedido().getId()
        );
    }

}
