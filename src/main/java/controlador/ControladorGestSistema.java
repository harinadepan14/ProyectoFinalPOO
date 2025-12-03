/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import java.util.ArrayList;
import logica.*;

/**
 *
 * @author juane
 */
public class ControladorGestSistema {
    
    private GestionSistema gestSistema;
    private FacturadorAdministrativo factAdmin;
    private Paciente paciente;

    public ControladorGestSistema() {
        this.gestSistema = new GestionSistema();
        this.factAdmin = new FacturadorAdministrativo("admin", "123", "Facturador Administrativo"); 
        
    }
    
    public GestionSistema getGestionSistema() {
        return this.gestSistema;
    }
    
    public String crearUsuario(String nombre, String contrasena, String cargo) {
        if (nombre == null || nombre.trim().isEmpty() || contrasena == null || contrasena.trim().isEmpty()) {
            return "El nombre y la contraseña no pueden estar vacíos.";
        }
        if (cargo.equals("Médico")) {
            Medico m = new Medico(nombre,contrasena,cargo);
            return this.gestSistema.crearUsuario(m);
        } else {
            FacturadorAdministrativo f = new FacturadorAdministrativo(nombre, contrasena, cargo);
            return this.gestSistema.crearUsuario(f);
        }
    }
    
    public String validarLoginControlador(String nombre, String contrasena, String cargo){
        return gestSistema.validarLogin(nombre, contrasena, cargo);
    }


    public String crearOrdenServicio(String documentoPaciente, ArrayList<Citas> serviciosSolicitados, String nombreCreador, String cargoCreador, String firmaCreador) {
        Paciente paciente = this.gestSistema.buscarPacientePorDocumento(documentoPaciente);
        if (paciente == null) {
            return "Error: No se encontró ningún paciente con el documento: " + documentoPaciente;
        }
        if (serviciosSolicitados == null || serviciosSolicitados.isEmpty()) {
            return "Error: Debe seleccionar al menos un servicio.";
        }
        String errorValidacion = this.gestSistema.validarRequisitosServicios(documentoPaciente, serviciosSolicitados);
        if (errorValidacion != null) {
            return errorValidacion;
        }
        return this.gestSistema.crearOrdenServicio(paciente, serviciosSolicitados, nombreCreador, cargoCreador, firmaCreador);
    }

    public Paciente buscarPacientePorDocumento(String documento) {
        return this.gestSistema.buscarPacientePorDocumento(documento);
    }
    
    public OrdenServicio buscarOrdenPorConsecutivo(String consecutivo) {
        return this.gestSistema.buscarOrdenPorConsecutivo(consecutivo);
    }

    public String registrarHistoriaClinica(String consecutivoOrden, String antecedentes, String observaciones, String tratamiento, String nombreMedico, String firmaMedico) {
        OrdenServicio orden = this.gestSistema.buscarOrdenPorConsecutivo(consecutivoOrden);
        if (orden == null) {
            return "Error: No se encontró la Orden de Servicio indicada.";
        }
        return this.gestSistema.registrarHistoriaClinica(orden, antecedentes, observaciones, tratamiento, nombreMedico, firmaMedico);
    }

    public String obtenerReporte() {
        return this.gestSistema.generarReporteEstadistico();
    }
    
    public String crearPaciente(String nombre, String documento, String telefono, String direccion){

       if (this.gestSistema.buscarPacientePorDocumento(documento) != null) {
           return "Error: Paciente ya existe.";
       }
       this.paciente = new Paciente(nombre,documento,telefono, direccion);
       return this.gestSistema.agregarPaciente(this.paciente);
    }



    public Paciente buscarPaciente(String documento) {
        return this.gestSistema.buscarPacientePorDocumento(documento);
    }

    public Medico buscarMedico(String nombre) {
        return this.gestSistema.buscarMedicoPorNombre(nombre);
    }

    public String modificarPaciente(String documento, String nombre, String telefono, String direccion) {
        boolean exito = this.gestSistema.modificarPaciente(documento, nombre, telefono, direccion);
        if (exito) {
            return "Datos del paciente actualizados correctamente.";
        } else {
            return "Error: No se pudo actualizar el paciente (no encontrado).";
        }
    }

    public String modificarMedico(String nombreOriginal, String nuevoNombre, String nuevaPass) {
        boolean exito = this.gestSistema.modificarMedico(nombreOriginal, nuevoNombre, nuevaPass);
        if (exito) {
            return "Datos del médico actualizados correctamente.";
        } else {
            return "Error: No se pudo actualizar el médico (no encontrado).";
        }
    }
    
    public ArrayList<Paciente> obtenerTodosLosPacientes() {
        return this.gestSistema.getPacientes();
    }

    public ArrayList<Medico> obtenerTodosLosMedicos() {
        return this.gestSistema.getMedicos();
    }

    public ArrayList<FacturadorAdministrativo> obtenerTodosLosFacturadores() {
        return this.gestSistema.getFactsAdmins();
    }
    
    public ArrayList<HistoriaClinica> consultarHistoriasPaciente(String documento) {
        return this.gestSistema.consultarHistoriasPorDocumento(documento);
        
    }
    
    public ArrayList<OrdenServicio> consultarOrdenesPaciente(String documento) {
        Paciente p = this.gestSistema.buscarPacientePorDocumento(documento);
        if (p == null) {
            return new ArrayList<>();
        }
        return this.gestSistema.consultarOrdenesPorDocumento(documento);
    }

    public String eliminarPaciente(String documento) {
        boolean eliminado = this.gestSistema.eliminarPaciente(documento);
        if (eliminado) {
            return "Paciente eliminado correctamente.";
        } else {
            return "Error: No se encontró el paciente.";
        }
    }

    public String eliminarMedico(String nombreUser) {
        boolean eliminado = this.gestSistema.eliminarMedico(nombreUser);
        if (eliminado) {
            return "Médico eliminado correctamente.";
        } else {
            return "Error: No se encontró el médico.";
        }
    }

}