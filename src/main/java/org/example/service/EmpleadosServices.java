package org.example.service;

import org.example.model.Empleado;
import org.example.repository.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadosServices {

    // INSERTAR
    public boolean insertarEmpleado(Empleado empleado) {
        String sql = "INSERT INTO empleados(nombre, puesto, tipo_jornada, email, telefono, fecha_contratacion, salario_hora, activo) " +
                "VALUES (?,?,?,?,?,?,?,?)";

        try (Connection conn = Conexion.getConectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getPuesto());
            stmt.setString(3, empleado.getTipoJornada());
            stmt.setString(4, empleado.getEmail());
            stmt.setString(5, empleado.getTelefono());
            stmt.setDate(6, Date.valueOf(empleado.getFechaContratacion()));
            stmt.setDouble(7, empleado.getSalarioHora());
            stmt.setBoolean(8, empleado.isActivo());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando empleado: " + e.getMessage());
            return false;
        }
    }

    // LISTAR TODOS
    public List<Empleado> listarEmpleados() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleados";

        try (Connection conn = Conexion.getConectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Empleado e = new Empleado(
                        rs.getInt("id_empleado"),
                        rs.getString("nombre"),
                        rs.getString("puesto"),
                        rs.getString("tipo_jornada"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getDate("fecha_contratacion").toLocalDate(),
                        rs.getDouble("salario_hora"),
                        rs.getBoolean("activo")
                );

                lista.add(e);
            }

        } catch (SQLException e) {
            System.out.println("Error listando empleados: " + e.getMessage());
        }

        return lista;
    }

    // BUSCAR POR ID
    public Empleado buscarPorId(int id) {
        String sql = "SELECT * FROM empleados WHERE id_empleado = ?";

        try (Connection conn = Conexion.getConectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Empleado(
                        rs.getInt("id_empleado"),
                        rs.getString("nombre"),
                        rs.getString("puesto"),
                        rs.getString("tipo_jornada"),
                        rs.getString("email"),
                        rs.getString("telefono"),
                        rs.getDate("fecha_contratacion").toLocalDate(),
                        rs.getDouble("salario_hora"),
                        rs.getBoolean("activo")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error buscando empleado: " + e.getMessage());
        }

        return null;
    }

    // ACTUALIZAR
    public boolean actualizarEmpleado(Empleado empleado) {
        String sql = "UPDATE empleados SET nombre=?, puesto=?, tipo_jornada=?, email=?, telefono=?, " +
                "fecha_contratacion=?, salario_hora=?, activo=? WHERE id_empleado=?";

        try (Connection conn = Conexion.getConectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, empleado.getNombre());
            stmt.setString(2, empleado.getPuesto());
            stmt.setString(3, empleado.getTipoJornada());
            stmt.setString(4, empleado.getEmail());
            stmt.setString(5, empleado.getTelefono());
            stmt.setDate(6, Date.valueOf(empleado.getFechaContratacion()));
            stmt.setDouble(7, empleado.getSalarioHora());
            stmt.setBoolean(8, empleado.isActivo());
            stmt.setInt(9, empleado.getIdEmpleado());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error actualizando empleado: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminarEmpleado(int id) {
        String sql = "DELETE FROM empleados WHERE id_empleado = ?";

        try (Connection conn = Conexion.getConectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error eliminando empleado: " + e.getMessage());
            return false;
        }
    }
}
