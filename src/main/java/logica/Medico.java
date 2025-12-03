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
public class Medico implements Serializable{
    
    private String contrasena;
    private String nombreUser;
    private String cargo;
    
    public Medico(String nombreUser, String contrasena, String cargo){
        this.nombreUser = nombreUser;
        this.contrasena = contrasena;
        this.cargo = cargo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getNombreUser() {
        return nombreUser;
    }

    public String getCargo() {
        return cargo;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public void setNombreUser(String nombreUser) {
        this.nombreUser = nombreUser;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    
    
}
