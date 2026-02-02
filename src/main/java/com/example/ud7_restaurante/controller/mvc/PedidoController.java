package com.example.ud7_restaurante.controller.mvc;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.ud7_restaurante.dto.LineaPedidoDTO;
import com.example.ud7_restaurante.dto.PedidoDTO;
import com.example.ud7_restaurante.service.LineaPedidoService;
import com.example.ud7_restaurante.service.PedidoService;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    private PedidoService pedidoService;
    private LineaPedidoService lineaPedidoService;

    public PedidoController(PedidoService pedidoService, LineaPedidoService lineaPedidoService){
        this.pedidoService = pedidoService;
        this.lineaPedidoService = lineaPedidoService;
    }

    @GetMapping
    public String mostrarPedidos(Model model){
        List<PedidoDTO> pedidos = pedidoService.obtenerPedidos(null);
        model.addAttribute("pedidos", pedidos);
        return "pedidos/pedidos";
    }

    @GetMapping("/{id}")
    public String mostrarPedido(Model model, @PathVariable Long id){
        PedidoDTO pedido = pedidoService.obtenerPedido(id);
        List<LineaPedidoDTO> lineasPedido = lineaPedidoService.obtenerLineasPedido(id);

        model.addAttribute("p", pedido);
        model.addAttribute("lineas", lineasPedido);
        return "pedidos/pedido";
    }
}
