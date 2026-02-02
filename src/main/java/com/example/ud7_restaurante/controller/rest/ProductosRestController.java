package com.example.ud7_restaurante.controller.rest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ud7_restaurante.dto.ProductoDTO;
import com.example.ud7_restaurante.model.Categoria;
import com.example.ud7_restaurante.service.ProductoService;

import jakarta.validation.Valid;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/api/productos")
public class ProductosRestController {

    private ProductoService productoService;

    public ProductosRestController (ProductoService productoService){

        this.productoService = productoService;
    }


    @GetMapping
    public ResponseEntity<List<ProductoDTO>> listarPedidos () {

        List<ProductoDTO> ldto = productoService.listarProductos();
        return ResponseEntity.ok(ldto);
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoDTO>> filtrarCategoria(@PathVariable Categoria categoria) {

        List<ProductoDTO> lpdto = productoService.listarCategoria(categoria);

        return ResponseEntity.ok(lpdto);
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> NuevoProducto(@Valid @RequestBody ProductoDTO pdto) {
       
        ProductoDTO dtoGuardado = productoService.nuevo(pdto);
        
        return ResponseEntity
        .created(URI.create("/api/productos/" + dtoGuardado.getId()))
        .body(dtoGuardado);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity elimnarProducto(@PathVariable Long id) {

        productoService.eliminarProducto(id);

        return ResponseEntity.noContent().build();
    }

    
    
}
