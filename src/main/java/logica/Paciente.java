/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.io.Serializable;

/**
 *
 * @author juane
 */
public class Paciente implements Serializable{
    private String nombre;
    private String documento;
    private String telefono;
    private String direccion;
    private boolean isMedicinaGeneral;
    
    public Paciente(String nombre, String documento, String telefono, String direccion){
        this.direccion = direccion;
        this.documento = documento;
        this.nombre = nombre;
        this.telefono = telefono;
        this.isMedicinaGeneral = false;
    }
    
    public String getDireccion(){
       return this.direccion; 
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setIsMedicinaGeneral(boolean isMedicinaGeneral) {
        this.isMedicinaGeneral = isMedicinaGeneral;
    }
    
    public String getDocumento(){
       return this.documento;
    }
    
    public String getTelefono(){
        return this.telefono;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
            
}
