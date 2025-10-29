package com.ecommerce.catalogo.infraestructure.entry_points;

import com.ecommerce.catalogo.domain.exception.CarritoNoFoundException;
import com.ecommerce.catalogo.domain.exception.UsuarioNoEncontradoException;
import com.ecommerce.catalogo.domain.model.Carrito;
import com.ecommerce.catalogo.domain.model.ItemCarrito;
import com.ecommerce.catalogo.domain.usecase.CarritoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/ecommerce/carrito")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoUseCase carritoUseCase;

    @PostMapping("/agregar")
    public ResponseEntity<Carrito> agregarItem(@RequestParam Long usuarioId, @RequestBody ItemCarrito item) {
        try {
            return ResponseEntity.ok(carritoUseCase.agregarProductoAlCarrito(usuarioId, item));
        }catch (UsuarioNoEncontradoException exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @GetMapping
    public ResponseEntity<Carrito> verCarrito(@RequestParam Long usuarioId) {
        return ResponseEntity.ok(carritoUseCase.verCarrito(usuarioId));
    }

    @DeleteMapping("/vaciar")
    public ResponseEntity<String> vaciar(@RequestParam Long carritoId) {
        carritoUseCase.vaciarCarrito(carritoId);
        return ResponseEntity.ok("Carrito vaciado correctamente");
    }

    @DeleteMapping("/eliminar/{productoId}")
    public ResponseEntity<Carrito> eliminarItemDelCarrito(
            @RequestParam Long usuarioId,
            @PathVariable Long productoId
    ) {
        Carrito carritoActualizado = carritoUseCase.eliminarProductoDelCarrito(usuarioId, productoId);
        return ResponseEntity.ok(carritoActualizado);
    }

    @PostMapping("/vender")
    public ResponseEntity<String> venderCarrito(@RequestParam Long usuarioId) {
        try {
            String mensaje = carritoUseCase.venderCarrito(usuarioId);
            return ResponseEntity.ok(mensaje);
        } catch (UsuarioNoEncontradoException | CarritoNoFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al procesar la venta");
        }
    }
}
