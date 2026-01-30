package org.example.service;

import org.example.model.Empleado;
import org.example.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoServices {

    private final EmpleadoRepository empleadoRepository;

    // Se utiliza únicamente el repositorio que gestiona la entidad Empleado (@Document)
    public EmpleadoServices(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    public Empleado insertarEmpleado(Empleado emp) {
        return empleadoRepository.save(emp);
    }

    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }

    public Empleado actualizarEmpleado(Empleado emp) {
        return empleadoRepository.save(emp);
    }

    public void eliminarEmpleado(int id) {
        empleadoRepository.deleteById(id);
    }
}