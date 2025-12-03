/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package logica;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


/**
 * Representa la Historia Clínica de un paciente.
 * Es inmutable una vez creada.
 * @author juane
 */
public class HistoriaClinica implements Serializable{
    
    private static int contadorHistorias = 1000;
    private final String consecutivoHistoria;
    private final LocalDateTime fechaHora;
    

    private final OrdenServicio ordenAsociada;

    private final String antecedentes;
    private final String observaciones;
    private final String tratamiento;
    

    private final String nombreMedico;
    private final String firmaMedico;

    public HistoriaClinica(OrdenServicio ordenAsociada, String antecedentes, 
                           String observaciones, String tratamiento, 
                           String nombreMedico, String firmaMedico) {
        
        this.consecutivoHistoria = "HC-" + contadorHistorias++;
        this.fechaHora = LocalDateTime.now();
        this.ordenAsociada = ordenAsociada;
        this.antecedentes = antecedentes;
        this.observaciones = observaciones;
        this.tratamiento = tratamiento;
        this.nombreMedico = nombreMedico;
        this.firmaMedico = firmaMedico;
    }


    public String getConsecutivoHistoria() { return consecutivoHistoria; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public OrdenServicio getOrdenAsociada() { return ordenAsociada; }
    public String getAntecedentes() { return antecedentes; }
    public String getObservaciones() { return observaciones; }
    public String getTratamiento() { return tratamiento; }
    public String getNombreMedico() { return nombreMedico; }
    
    public Paciente getPaciente() {
        return ordenAsociada.getPaciente();
    }

    @Override
    public String toString() {
        return "Historial " + consecutivoHistoria + " - Paciente: " + getPaciente().getNombre();
    }
}
