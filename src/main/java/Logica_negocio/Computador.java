/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logica_negocio;

/**
 *
 * @author anaco
 */
public class Computador {
    private String serial;
    public String  tipoCpu;
    public String procesador;
    public String modelo;
    public String ram;

    public Computador() {
    }

    public Computador(String serial, String tipoCpu, String procesador, String modelo, String ram) {
        this.serial = serial;
        this.tipoCpu = tipoCpu;
        this.procesador = procesador;
        this.modelo = modelo;
        this.ram = ram;
    }

    public String  getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getTipoCpu() {
        return tipoCpu;
    }

    public void setTipoCpu(String tipoCpu) {
        this.tipoCpu = tipoCpu;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }
    
    
    
    
    
    
    
    
    
    
}
