package org.example.entity;

import java.time.LocalDateTime;

public class CajaAlmacen {
    private int correlativo;
    private LocalDateTime fechaIngreso;

    public CajaAlmacen(int correlativo, LocalDateTime fechaIngreso) {
        this.correlativo = correlativo;
        this.fechaIngreso = fechaIngreso;
    }

    public int getCorrelativo() {
        return correlativo;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    @Override
    public String toString() {
        return "CajaAlmacen{" +
                "correlativo=" + correlativo +
                ", fechaIngreso=" + fechaIngreso +
                '}';
    }
}