package com.practica.crudproductos.controller;

import com.practica.crudproductos.model.Producto;
import org.springframework.web.bind.annotation.*;
import com.practica.crudproductos.repository.ProductoRepository;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto){
        return productoRepository.save(producto);
    }

    @GetMapping
    public List<Producto> obtenerProductos(){
        return productoRepository.findAll();
    }

    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Long id, @RequestBody Producto productoActualizado){

        Producto producto = productoRepository.findById(id).orElseThrow(()-> new RuntimeException("Producto no encontrado"));

        producto.setNombre(productoActualizado.getNombre());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setCantidad(productoActualizado.getCantidad());

        return productoRepository.save(producto);
    }

    @DeleteMapping("/{id}")
    public String eliminarProducto(@PathVariable Long id){

        if(!productoRepository.existsById(id)){
            throw new RuntimeException("Producto no encontrado");
        }

        productoRepository.deleteById(id);
        return "Producto Elminiado";
    }


}
