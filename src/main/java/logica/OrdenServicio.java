/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * 
 * 
 * @author juane
 */
public class OrdenServicio implements Serializable{
    

    private static int contadorOrdenes = 1000;
    private final String consecutivo;
    
    private final LocalDateTime fechaHoraCreacion;
    private final Paciente paciente;
    private final ArrayList<Citas> serviciosSolicitados;
    
    private final String nombreCreador;
    private final String cargoCreador;
    private final String firmaCreador; 
    
    public OrdenServicio(Paciente paciente, ArrayList<Citas> serviciosSolicitados, 
                         String nombreCreador, String cargoCreador, String firmaCreador) 
    {
 
        this.consecutivo = "ORD-" + contadorOrdenes++;
        

        this.fechaHoraCreacion = LocalDateTime.now();
        
 
        this.paciente = paciente;
        
        this.serviciosSolicitados = serviciosSolicitados;
        

        this.nombreCreador = nombreCreador;
        this.cargoCreador = cargoCreador;
        this.firmaCreador = firmaCreador;
    }
    

    
    public String getConsecutivo() {
        return consecutivo;
    }

    public LocalDateTime getFechaHoraCreacion() {
        return fechaHoraCreacion;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public ArrayList<Citas> getServiciosSolicitados() {
        return serviciosSolicitados;
    }

    public String getNombreCreador() {
        return nombreCreador;
    }

    public String getCargoCreador() {
        return cargoCreador;
    }

    public String getFirmaCreador() {
        return firmaCreador;
    }
    
    @Override
    public String toString() {
        return "Orden N° " + consecutivo + 
               " | Fecha: " + fechaHoraCreacion.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) +
               " | Paciente: " + paciente.getNombre() + 
               " (" + paciente.getDocumento() + ")" +
               " | Servicios: " + serviciosSolicitados.toString();
    }
}
