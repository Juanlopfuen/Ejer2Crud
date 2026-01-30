package org.example.model;

import org.bson.Document;

import java.time.LocalDate;

public class EmpleadoMongo {

    private int idEmpleado;
    private String nombre;
    private String puesto;
    private String tipoJornada;
    private String email;
    private String telefono;
    private LocalDate fechaContratacion;
    private double salarioHora;
    private boolean activo;

    public EmpleadoMongo(int idEmpleado, String nombre, String email) {
    }

    // Constructor DESDE Empleado JPA
    public EmpleadoMongo(Empleado empleado) {
        this.idEmpleado = empleado.getIdEmpleado();
        this.nombre = empleado.getNombre();
        this.puesto = empleado.getPuesto();
        this.tipoJornada = empleado.getTipoJornada();
        this.email = empleado.getEmail();
        this.telefono = empleado.getTelefono();
        this.fechaContratacion = empleado.getFechaContratacion();
        this.salarioHora = empleado.getSalarioHora();
        this.activo = empleado.isActivo();
    }

    // Conversión a Document (MongoDB)
    public Document toDocument() {
        return new Document("idEmpleado", idEmpleado)
                .append("nombre", nombre)
                .append("puesto", puesto)
                .append("tipoJornada", tipoJornada)
                .append("email", email)
                .append("telefono", telefono)
                .append("fechaContratacion", fechaContratacion)
                .append("salarioHora", salarioHora)
                .append("activo", activo);
    }
}
