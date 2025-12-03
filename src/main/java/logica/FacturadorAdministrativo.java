/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author juane
 */
public class FacturadorAdministrativo implements Serializable{
    
    private String contrasena;
    private String nombreUser;
    private String cargo;
    
    public FacturadorAdministrativo(String nombreUser, String contrasena,String cargo){
        this.nombreUser = nombreUser;
        this.contrasena = contrasena;
        this.cargo = cargo;
    }
    
    public FacturadorAdministrativo() {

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
    
    public String crearPaciente(Paciente paciente, ArrayList<Paciente> pacientes){

        for(Paciente pas: pacientes){
            if (paciente.getDocumento().equals(pas.getDocumento())){
                return "El Paciente ya se encuentra registrado.";
            }
        }    
        pacientes.add(paciente);
        return "Paciente ingresado";
    }    
}
