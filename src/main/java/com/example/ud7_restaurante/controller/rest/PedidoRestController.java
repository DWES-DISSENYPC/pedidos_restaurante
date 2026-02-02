package com.example.ud7_restaurante.controller.rest;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.ud7_restaurante.dto.PedidoDTO;
import com.example.ud7_restaurante.service.PedidoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoRestController {

    private PedidoService pedidoService;

    public PedidoRestController(PedidoService pedidoService){
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public ResponseEntity<List<PedidoDTO>> obtenerPedidos(@RequestParam(required = false) Double precio){
        List<PedidoDTO> listaDTO = pedidoService.obtenerPedidos(precio);
        return ResponseEntity.ok(listaDTO);
    }

    

    @PostMapping
    public ResponseEntity<PedidoDTO> añadirPedido(@Valid @RequestBody PedidoDTO dto){
        PedidoDTO pedido = pedidoService.añadirPedido(dto);
        return ResponseEntity
            .created(URI.create("/api/pedidos/" + pedido.getId()))
            .body(pedido);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PedidoDTO> actualizarPedido (@PathVariable Long id, @Valid @RequestBody PedidoDTO dto) {
        dto.setId(id);
        PedidoDTO dtoactualizado = pedidoService.modificar(dto);

        return ResponseEntity.ok(dtoactualizado);
        
    }
}
