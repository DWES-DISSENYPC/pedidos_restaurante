package com.example.ud7_restaurante.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.ud7_restaurante.dto.ProductoDTO;
import com.example.ud7_restaurante.exception.ConflictoException;
import com.example.ud7_restaurante.exception.RecursoNoEncontradoException;
import com.example.ud7_restaurante.model.Categoria;
import com.example.ud7_restaurante.model.Producto;
import com.example.ud7_restaurante.repository.ProductoRepository;

@Service
public class ProductoService {

    private ProductoRepository productoRepository;

    public ProductoService (ProductoRepository productoRepository) {

        this.productoRepository = productoRepository;

    }

    public List<ProductoDTO> listarProductos () {

        List<Producto> lp = productoRepository.findAll();
        List<ProductoDTO> ldto = new ArrayList<>();

        for (Producto p: lp) {

            ldto.add(entityToDTO(p));
        }

        return ldto;
    }

    public List<ProductoDTO> listarCategoria(Categoria categoria) {

        List<Producto> lp = productoRepository.findByCategoria(categoria);
        List<ProductoDTO> lpdto = new ArrayList<>();
        
        if(lp.isEmpty()) throw new RecursoNoEncontradoException(("No hay productos de esa categoria"));

        for (Producto p : lp) {

            lpdto.add(entityToDTO(p));
        }

        return lpdto;
    }
    @Transactional
    public ProductoDTO nuevo(ProductoDTO dto) {
        Producto p = dtoToEntity(dto);

        if (productoRepository.existsByNombre(dto.getNombre())) throw new ConflictoException("El producto y existe");

        Producto guardado = productoRepository.save(p);
        
        ProductoDTO dtoGuardado = entityToDTO(guardado);

        return dtoGuardado;


    }
    @Transactional
    public void eliminarProducto(Long id) {

        if(!productoRepository.existsById(id)) throw new RecursoNoEncontradoException("No existe el producto que quieres eliminar");

            // productoRepository.deleteById(id);
        Producto p = productoRepository.findById(id).get();
        p.setActivo(false);

return;

    }

    private ProductoDTO entityToDTO(Producto p) {
        
        return new ProductoDTO (

            p.getId(),
            p.getNombre(),
            p.getDescripcion(),
            p.getPrecio(),
            p.getCategoria(),
            p.getActivo()

        );

    }

    private Producto dtoToEntity(ProductoDTO dto) {

        return new Producto(
            dto.getId(),
            dto.getNombre(),
            dto.getDescripcion(),
            dto.getPrecio(),
            dto.getCategoria(),
            dto.getActivo()
            

        );
    }

}
