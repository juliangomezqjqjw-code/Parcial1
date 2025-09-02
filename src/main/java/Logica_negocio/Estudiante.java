/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_negocio;

/**
 *
 * @author anaco
 */
public class Estudiante {
    public String nombre;
    public String apellido;
    public String identificacion;
    public String codigo;
    public String direccion;
    public Computador objComputador;

    public Estudiante() {
    }

    public Estudiante(String nombre, String apellido, String identificacion, String codigo, String direccion, Computador objComputador) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.identificacion = identificacion;
        this.codigo = codigo;
        this.direccion = direccion;
        this.objComputador = objComputador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Computador getObjComputador() {
        return objComputador;
    }

    public void setObjComputador(Computador objComputador) {
        this.objComputador = objComputador;
    }

            
    
    
    
    
    
    
    
    
    
}
