package com.jacs.proyectomicroservicios.controller;

import com.jacs.proyectomicroservicios.model.CuentaAhorros;
import com.jacs.proyectomicroservicios.service.CuentaAhorrosService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/cuentas")
public class CuentaAhorrosController {

    private final CuentaAhorrosService service;

    public CuentaAhorrosController(CuentaAhorrosService service) {
        this.service = service;
    }

    // GET /cuentas/healthcheck
    @GetMapping("/healthcheck")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Servicio CuentaAhorros Ok!");
    }

    // POST /cuentas  → Insertar
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody CuentaAhorros cuenta) {
        try {
            service.agregar(cuenta);
            return ResponseEntity.status(HttpStatus.CREATED).body(cuenta);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET /cuentas  → Listar todos
    @GetMapping
    public ResponseEntity<List<CuentaAhorros>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    // GET /cuentas/filtrar?titular=X&estado=Y  → Listar con filtro (server-side)
    @GetMapping("/filtrar")
    public ResponseEntity<List<CuentaAhorros>> filtrar(
            @RequestParam(required = false) String titular,
            @RequestParam(required = false) String estado) {
        return ResponseEntity.ok(service.listarConFiltro(titular, estado));
    }

    // GET /cuentas/buscar?titular=X  → Buscar por titular
    @GetMapping("/buscar")
    public ResponseEntity<List<CuentaAhorros>> buscarPorTitular(
            @RequestParam String titular) {
        return ResponseEntity.ok(service.buscarPorTitular(titular));
    }

    // GET /cuentas/{numero}  → Buscar por número
    @GetMapping("/{numero}")
    public ResponseEntity<?> buscarPorNumero(@PathVariable int numero) {
        try {
            return ResponseEntity.ok(service.buscarPorNumero(numero));
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // DELETE /cuentas/{numero}  → Eliminar (marca como Inactivo)
    @DeleteMapping("/{numero}")
    public ResponseEntity<?> eliminar(@PathVariable int numero) {
        try {
            boolean resultado = service.eliminar(numero);
            if (resultado) {
                return ResponseEntity.ok("Cuenta " + numero + " eliminada (Inactivo)");
            }
            return ResponseEntity.badRequest().body("La cuenta ya estaba inactiva");
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // PUT /cuentas/{numero}  → Actualizar
    @PutMapping("/{numero}")
    public ResponseEntity<?> actualizar(@PathVariable int numero,
                                        @RequestBody CuentaAhorros datos)
    {
        try {
            CuentaAhorros actualizada = service.actualizar(numero, datos);
            return ResponseEntity.ok(actualizada);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
