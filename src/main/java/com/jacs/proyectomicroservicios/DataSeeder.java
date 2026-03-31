package com.jacs.proyectomicroservicios;

import com.jacs.proyectomicroservicios.model.CuentaAhorros;
import com.jacs.proyectomicroservicios.service.CuentaAhorrosService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CuentaAhorrosService service;

    public DataSeeder(CuentaAhorrosService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) {
        service.agregar(new CuentaAhorros(1001, "Juan Pérez",
                500000.0, 0.03, LocalDateTime.of(2024, 1, 15, 9, 0)));
        service.agregar(new CuentaAhorros(1002, "María García",
                750000.0, 0.035, LocalDateTime.of(2024, 3, 20, 10, 30)));
        service.agregar(new CuentaAhorros(1003, "Carlos López",
                300000.0, 0.025, LocalDateTime.of(2025, 6, 5, 8, 0)));
        service.agregar(new CuentaAhorros(1004, "Ana Martínez",
                1200000.0, 0.04, LocalDateTime.of(2025, 11, 1, 14, 0)));

        System.out.println(">>> DataSeeder: 4 cuentas de ahorros cargadas.");
    }
}
