package modelo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jhosepbv
 */
import modelo.diagnostico.Diagnostico;

public class Estudiante {
   
    private int idEstudiante;
    private String dni;
    private String nombres;
    private String apellidos;
    private String sexo;
    private String fechaNacimiento;
    private String grado;
    private String seccion;

    private Diagnostico diagnostico;

    public Estudiante() {
    }

    public Estudiante(int idEstudiante, String dni, String nombres,
            String apellidos, String sexo,
            String fechaNacimiento,
            String grado, String seccion,
            Diagnostico diagnostico) {

        this.idEstudiante = idEstudiante;
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.sexo = sexo;
        this.fechaNacimiento = fechaNacimiento;
        this.grado = grado;
        this.seccion = seccion;
        this.diagnostico = diagnostico;
    }

    // Getters y Setters

    @Override
    public String toString() {
        return nombres + " " + apellidos;
    }
}
