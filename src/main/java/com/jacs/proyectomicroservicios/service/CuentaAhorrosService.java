package com.jacs.proyectomicroservicios.service;

import com.jacs.proyectomicroservicios.model.CuentaAhorros;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CuentaAhorrosService {

    private final List<CuentaAhorros> cuentas = new ArrayList<>();

    public void agregar(CuentaAhorros cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta no puede ser nula");
        }
        boolean existe = cuentas.stream()
                .anyMatch(c -> c.getNumeroCuenta() == cuenta.getNumeroCuenta());
        if (existe) {
            throw new IllegalArgumentException("Ya existe una cuenta con el número: " + cuenta.getNumeroCuenta());
        }
        cuenta.setEstado("Activo");
        cuentas.add(cuenta);
    }

    public CuentaAhorros buscarPorNumero(int numeroCuenta) {
        return cuentas.stream()
                .filter(c -> c.getNumeroCuenta() == numeroCuenta)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Cuenta no encontrada: " + numeroCuenta));
    }

    public List<CuentaAhorros> buscarPorTitular(String titular) {
        return cuentas.stream()
                .filter(c -> c.getTitular().toLowerCase().contains(titular.toLowerCase()))
                .sorted(Comparator.comparingInt(CuentaAhorros::getNumeroCuenta))
                .collect(Collectors.toList());
    }

    public List<CuentaAhorros> listar() {
        return cuentas.stream()
                .sorted(Comparator.comparingInt(CuentaAhorros::getNumeroCuenta))
                .collect(Collectors.toList());
    }

    public List<CuentaAhorros> listarConFiltro(String titular, String estado) {
        return cuentas.stream()
                .filter(c -> titular == null || titular.isBlank()
                        || c.getTitular().toLowerCase().contains(titular.toLowerCase()))
                .filter(c -> estado == null || estado.isBlank()
                        || c.getEstado().equalsIgnoreCase(estado))
                .sorted(Comparator.comparingInt(CuentaAhorros::getNumeroCuenta))
                .collect(Collectors.toList());
    }

    public boolean eliminar(int numeroCuenta) {
        CuentaAhorros c = buscarPorNumero(numeroCuenta);
        if ("Activo".equalsIgnoreCase(c.getEstado())) {
            c.setEstado("Inactivo");
            return true;
        }
        return false;
    }

    public CuentaAhorros actualizar(int numeroCuenta, CuentaAhorros datos) {
        CuentaAhorros c = buscarPorNumero(numeroCuenta);
        if (datos.getTitular() != null && !datos.getTitular().trim().isEmpty()) {
            c.setTitular(datos.getTitular());
        }
        if (datos.getSaldo() >= 200000.0) {
            c.setSaldo(datos.getSaldo());
        }
        if (datos.getTasaInteres() > 0) {
            c.setTasaInteres(datos.getTasaInteres());
        }
        if (datos.getEstado() != null && !datos.getEstado().trim().isEmpty()) {
            c.setEstado(datos.getEstado());
        }
        return c;
    }
}
