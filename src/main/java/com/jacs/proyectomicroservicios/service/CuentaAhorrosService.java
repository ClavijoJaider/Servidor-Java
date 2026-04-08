package com.jacs.proyectomicroservicios.service;

import com.jacs.proyectomicroservicios.model.CuentaAhorros;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CuentaAhorrosService {

    private final Map<Integer, CuentaAhorros> cuentas = new HashMap<>();

    public void agregar(CuentaAhorros cuenta)
    {
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta no puede ser nula");
        }
        if (cuentas.containsKey(cuenta.getNumeroCuenta())) {
            throw new IllegalArgumentException("Ya existe una cuenta con el número: " + cuenta.getNumeroCuenta());
        }
        cuenta.setEstado("Activo");
        cuentas.put(cuenta.getNumeroCuenta(), cuenta);
    }

    public CuentaAhorros buscarPorNumero(int numeroCuenta) {
        CuentaAhorros c = cuentas.get(numeroCuenta);
        if (c == null) {
            throw new NoSuchElementException("Cuenta no encontrada: " + numeroCuenta);
        }
        return c;
    }

    public List<CuentaAhorros> buscarPorTitular(String titular) {
        return cuentas.values().stream()
                .filter(c -> c.getTitular().toLowerCase().contains(titular.toLowerCase()))
                .sorted(Comparator.comparingInt(CuentaAhorros::getNumeroCuenta))
                .collect(Collectors.toList());
    }

    public List<CuentaAhorros> listar() {
        return cuentas.values().stream()
                .sorted(Comparator.comparingInt(CuentaAhorros::getNumeroCuenta))
                .collect(Collectors.toList());
    }

    public List<CuentaAhorros> listarConFiltro(String titular, String estado) {
        return cuentas.values().stream()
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
