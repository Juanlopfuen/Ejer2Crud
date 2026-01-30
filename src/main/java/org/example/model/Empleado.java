package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import java.time.LocalDate;

// CAMBIO 1: @Entity se cambia por @Document
// "collection" es el nombre de la carpeta en Compass
@Document(collection = "Empleados")
public class Empleado {

    // CAMBIO 2: Usamos @Id de Spring Data, no de Jakarta Persistence
    @Id
    private int idEmpleado; // Ojo: MongoDB no autoincrementa 'int' automáticamente como SQL

    private String nombre;
    private String puesto;
    private String tipoJornada;
    private String email;
    private String telefono;
    private LocalDate fechaContratacion;
    private double salarioHora;
    private boolean activo;

    // Constructor vacío
    public Empleado() {
    }

    // Constructor sin ID
    public Empleado(String nombre, String puesto, String tipoJornada, String email, String telefono,
                    LocalDate fechaContratacion, double salarioHora, boolean activo) {
        this.nombre = nombre;
        this.puesto = puesto;
        this.tipoJornada = tipoJornada;
        this.email = email;
        this.telefono = telefono;
        this.fechaContratacion = fechaContratacion;
        this.salarioHora = salarioHora;
        this.activo = activo;
    }

    // Constructor completo
    public Empleado(int idEmpleado, String nombre, String puesto, String tipoJornada, String email,
                    String telefono, LocalDate fechaContratacion, double salarioHora, boolean activo) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.puesto = puesto;
        this.tipoJornada = tipoJornada;
        this.email = email;
        this.telefono = telefono;
        this.fechaContratacion = fechaContratacion;
        this.salarioHora = salarioHora;
        this.activo = activo;
    }

    // Getters y Setters (Iguales que antes)
    public int getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(int idEmpleado) { this.idEmpleado = idEmpleado; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }

    public String getTipoJornada() { return tipoJornada; }
    public void setTipoJornada(String tipoJornada) { this.tipoJornada = tipoJornada; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public LocalDate getFechaContratacion() { return fechaContratacion; }
    public void setFechaContratacion(LocalDate fechaContratacion) { this.fechaContratacion = fechaContratacion; }

    public double getSalarioHora() { return salarioHora; }
    public void setSalarioHora(double salarioHora) { this.salarioHora = salarioHora; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public String toString() {
        return idEmpleado + " | " + nombre + " | " + puesto + " | " + tipoJornada +
                " | " + email + " | " + telefono + " | " + fechaContratacion +
                " | €" + salarioHora + " | Activo: " + activo;
    }
}