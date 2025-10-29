package com.ecommerce.catalogo.domain.usecase;

import com.ecommerce.catalogo.domain.model.Producto;
import com.ecommerce.catalogo.domain.model.gateway.ProductoGateway;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ProductoUseCase {

    private final ProductoGateway productoGateway;


    public Producto guardarProducto(Producto producto) {
        return productoGateway.guardar(producto);
    }


    public Producto obtenerProducto(Long id) {
        try {
            return productoGateway.buscarPorId(id);
        }catch (Exception e){
            System.out.println(e.getMessage());
            return new Producto();
        }
    }

    public List<Producto> obtenerTodos() {
        return productoGateway.obtenerTodos();
    }

    public Producto actualizarProducto(Producto producto) {
        if (producto.getId() == null) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo para actualizar.");
        }

        return productoGateway.actualizarProducto(producto);
    }

    public void eliminarProducto(Long id) {
        productoGateway.eliminar(id);
    }
}
