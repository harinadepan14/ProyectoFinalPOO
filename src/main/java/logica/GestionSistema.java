/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.util.ArrayList;

/**
 *
 * @author juane
 */
public class GestionSistema {
    

    private static final String ARCHIVO_PACIENTES = "pacientes.dat";
    private static final String ARCHIVO_MEDICOS = "medicos.dat";
    private static final String ARCHIVO_ORDENES = "ordenes.dat";
    private static final String ARCHIVO_HISTORIAS = "historias.dat";
    private static final String ARCHIVO_FACTURADORES = "facturadores.dat";
    
    private ArrayList<Paciente> pacientes;
    private ArrayList<FacturadorAdministrativo> factAdmins;
    private ArrayList<Medico> medicos;
    private ArrayList<OrdenServicio> ordenes;
    private ArrayList<HistoriaClinica> historiasClinicas;
    
    public GestionSistema() {
        this.pacientes = new ArrayList<>();
        this.factAdmins = new ArrayList<>(); 
        this.medicos = new ArrayList<>(); 
        this.ordenes = new ArrayList<>();
        this.historiasClinicas = new ArrayList<>();
        this.factAdmins.add(new FacturadorAdministrativo("admin", "123", "Facturador Administrativo"));
        
        cargarTodo();
    }
    
    public ArrayList getPacientes(){
       return this.pacientes;
    }
    
    public ArrayList getFactsAdmins(){
       return this.factAdmins;
    }
        
    public ArrayList getMedicos(){
       return this.medicos;
    }
    
    public ArrayList<OrdenServicio> getOrdenes() {
        return this.ordenes;
    }
    
    private void cargarTodo() {
        this.pacientes = (ArrayList<Paciente>) ArchivoDatos.cargarDatos(ARCHIVO_PACIENTES);
        this.medicos = (ArrayList<Medico>) ArchivoDatos.cargarDatos(ARCHIVO_MEDICOS);
        this.ordenes = (ArrayList<OrdenServicio>) ArchivoDatos.cargarDatos(ARCHIVO_ORDENES);
        this.historiasClinicas = (ArrayList<HistoriaClinica>) ArchivoDatos.cargarDatos(ARCHIVO_HISTORIAS);

        if (this.pacientes == null) this.pacientes = new ArrayList<>();
        if (this.medicos == null) this.medicos = new ArrayList<>();
        if (this.ordenes == null) this.ordenes = new ArrayList<>();
        if (this.historiasClinicas == null) this.historiasClinicas = new ArrayList<>();
    }
    
    
    public String agregarPaciente(Paciente paciente) {
        this.pacientes.add(paciente);
        ArchivoDatos.guardarDatos(this.pacientes, ARCHIVO_PACIENTES); // <--- GUARDAR
        return "Paciente registrado correctamente.";
    }
    
    public String crearUsuario(FacturadorAdministrativo factAdmin) {
        for (FacturadorAdministrativo f : factAdmins) {
            if (f.getContrasena().equals(factAdmin.getContrasena())) {
                return "Ya existe un facturador con esa contraseña";
            }
        }
        factAdmins.add(factAdmin);
        ArchivoDatos.guardarDatos(this.factAdmins, ARCHIVO_FACTURADORES);
        return "Facturador creado correctamente";
    }
    
    
    public String crearUsuario(Medico medico) {
        for (Medico m : medicos) {
            if (m.getContrasena().equals(medico.getContrasena())) {
                return "Ya existe un médico con esa contraseña";
            }
        }
        medicos.add(medico);
        ArchivoDatos.guardarDatos(this.medicos, ARCHIVO_MEDICOS);
        return "Médico creado correctamente";
    }
    
    public String validarLogin(String nombre, String contrasena, String cargo) {

        for (Medico m : this.medicos) {
            if (m.getNombreUser().equals(nombre) &&
                m.getContrasena().equals(contrasena) &&
                m.getCargo().equals(cargo))  
            {
                return m.getCargo(); 
            }
        }

        for (FacturadorAdministrativo f : this.factAdmins) {
            if (f.getNombreUser().equals(nombre) &&
                f.getContrasena().equals(contrasena) &&
                f.getCargo().equals(cargo))  
            {

                return f.getCargo();
            }
        }


        return "ERROR_LOGIN"; 
    }
    
    public Paciente buscarPacientePorDocumento(String documento) {
        for (Paciente p : pacientes) {
            if (p.getDocumento().equals(documento)) {
                return p;
            }
        }
        return null;
    }
    

    public String crearOrdenServicio(Paciente paciente, ArrayList<Citas> servicios, 
                                     String nombreCreador, String cargoCreador, 
                                     String firmaCreador) 
    {

        if (paciente == null) {
            return "Error interno: Paciente no debe ser nulo."; 
        }
        if (servicios == null || servicios.isEmpty()) {
            return "Error: La lista de servicios está vacía.";
        }
        
  
        OrdenServicio nuevaOrden = new OrdenServicio(paciente, servicios, 
                                                     nombreCreador, cargoCreador, 
                                                     firmaCreador);
        
 
        this.ordenes.add(nuevaOrden);
        
        ArchivoDatos.guardarDatos(this.ordenes, ARCHIVO_ORDENES);

        return "Orden de Servicio creada con éxito. Consecutivo: " + nuevaOrden.getConsecutivo();
    }
    
    
    public ArrayList<OrdenServicio> consultarOrdenesPorDocumento(String documentoPaciente) {
        ArrayList<OrdenServicio> ordenesDelPaciente = new ArrayList<>();
        

        for (OrdenServicio orden : this.ordenes) {
   
            if (orden.getPaciente().getDocumento().equals(documentoPaciente)) {
                ordenesDelPaciente.add(orden);
            }
        }
        
        return ordenesDelPaciente;
    }
    
    
    
    private boolean tieneHistoriaMedicinaGeneral(String documentoPaciente) {
        for (OrdenServicio orden : this.ordenes) {

            if (orden.getPaciente().getDocumento().equals(documentoPaciente)) {

                for (Citas servicio : orden.getServiciosSolicitados()) {
                    if (servicio == Citas.CONSULTA_EXTERNA) {
                        return true;
                    }
                }
            }
        }
        return false; 
    }


    public String validarRequisitosServicios(String documentoPaciente, ArrayList<Citas> serviciosSolicitados) {
        boolean haPasadoPorGeneral = tieneHistoriaMedicinaGeneral(documentoPaciente);

        for (Citas servicio : serviciosSolicitados) {

            if (servicio == Citas.VACUNACION || 
                servicio == Citas.FISIOTERAPIA || 
                servicio == Citas.CONSULTA_EXTERNA) {
                continue;
            }


            if (!haPasadoPorGeneral) {
                return "Bloqueo: El servicio " + servicio.name() + " requiere haber pasado primero por Consulta Externa (Medicina General).";
            }
        }
        
        return null;
    }
    
    


    public OrdenServicio buscarOrdenPorConsecutivo(String consecutivo) {
        for (OrdenServicio orden : this.ordenes) {
            if (orden.getConsecutivo().equals(consecutivo)) {
                return orden;
            }
        }
        return null;
    }


    public String registrarHistoriaClinica(OrdenServicio orden, String antecedentes, 
                                           String observaciones, String tratamiento, 
                                           String nombreMedico, String firmaMedico) {
        

        for (HistoriaClinica hc : historiasClinicas) {
            if (hc.getOrdenAsociada().getConsecutivo().equals(orden.getConsecutivo())) {
                return "Error: Esta orden de servicio ya fue atendida y tiene historia clínica.";
            }
        }

        HistoriaClinica nuevaHistoria = new HistoriaClinica(orden, antecedentes, observaciones, tratamiento, nombreMedico, firmaMedico);
        this.historiasClinicas.add(nuevaHistoria);
        
        ArchivoDatos.guardarDatos(this.historiasClinicas, ARCHIVO_HISTORIAS);
        
        return "Historia Clínica registrada con éxito. Consecutivo: " + nuevaHistoria.getConsecutivoHistoria();
    }
    

    public ArrayList<HistoriaClinica> getHistoriasClinicas() {
        return this.historiasClinicas;
    }
    
    
    public String generarReporteEstadistico() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("       REPORTE GENERAL - HOSPIPOO        \n");
        sb.append("=========================================\n\n");


        sb.append("--- TOTALES ---\n");
        sb.append("Total Pacientes Registrados: ").append(this.pacientes.size()).append("\n");
        sb.append("Total Órdenes de Servicio:   ").append(this.ordenes.size()).append("\n");
        sb.append("Total Historias Clínicas:    ").append(this.historiasClinicas.size()).append("\n");
        sb.append("\n");


        sb.append("--- CONSULTAS POR MÉDICO ---\n");
        ArrayList<String> medicosNombres = new ArrayList<>();
        // Obtener lista única de médicos que han atendido
        for (HistoriaClinica hc : this.historiasClinicas) {
            if (!medicosNombres.contains(hc.getNombreMedico())) {
                medicosNombres.add(hc.getNombreMedico());
            }
        }
 
        for (String med : medicosNombres) {
            int count = 0;
            for (HistoriaClinica hc : this.historiasClinicas) {
                if (hc.getNombreMedico().equals(med)) {
                    count++;
                }
            }
            sb.append("Dr/a. ").append(med).append(": ").append(count).append(" consultas\n");
        }
        sb.append("\n");


        sb.append("--- CONSULTAS POR ESPECIALIDAD ---\n");
        for (Citas especialidad : Citas.values()) {
            int countEsp = 0;
            for (HistoriaClinica hc : this.historiasClinicas) {

                if (hc.getOrdenAsociada().getServiciosSolicitados().contains(especialidad)) {
                    countEsp++;
                }
            }
            if (countEsp > 0) {
                sb.append(especialidad.name()).append(": ").append(countEsp).append("\n");
            }
        }
        sb.append("\n");

        sb.append("--- DETALLE DE PACIENTES ---\n");
        for (Paciente p : this.pacientes) {
            sb.append("Doc: ").append(p.getDocumento())
              .append(" - Nombre: ").append(p.getNombre())
              .append(" - Tel: ").append(p.getTelefono()).append("\n");
        }

        return sb.toString();
    }
    
    public Medico buscarMedicoPorNombre(String nombreUser) {
        for (Medico m : medicos) {
            if (m.getNombreUser().equals(nombreUser)) {
                return m;
            }
        }
        return null;
    }

    public boolean modificarPaciente(String documento, String nuevoNombre, String nuevoTel, String nuevaDir) {
        Paciente p = buscarPacientePorDocumento(documento);
        if (p != null) {
            p.setNombre(nuevoNombre);
            p.setTelefono(nuevoTel);
            p.setDireccion(nuevaDir);
            ArchivoDatos.guardarDatos(this.pacientes, ARCHIVO_PACIENTES);
            return true;
        }
        return false;
    }

    public boolean modificarMedico(String nombreOriginal, String nuevoNombre, String nuevaPass) {
        Medico m = buscarMedicoPorNombre(nombreOriginal);
        if (m != null) {
            m.setNombreUser(nuevoNombre);
            m.setContrasena(nuevaPass);
            ArchivoDatos.guardarDatos(this.medicos, ARCHIVO_MEDICOS);
            return true;
        }
        return false;
    }
    
    public ArrayList<HistoriaClinica> consultarHistoriasPorDocumento(String documentoPaciente) {
        ArrayList<HistoriaClinica> lista = new ArrayList<>();
        for (HistoriaClinica hc : this.historiasClinicas) {
            if (hc.getPaciente().getDocumento().equals(documentoPaciente)) {
                lista.add(hc);
            }
        }
        return lista;
    }
    
    
    public boolean eliminarPaciente(String documento) {
        Paciente p = buscarPacientePorDocumento(documento);
        if (p != null) {
            this.pacientes.remove(p);
            ArchivoDatos.guardarDatos(this.pacientes, ARCHIVO_PACIENTES);
            return true;
        }
        return false;
    }

 
    public boolean eliminarMedico(String nombreUser) {
        Medico m = buscarMedicoPorNombre(nombreUser);
        if (m != null) {
            this.medicos.remove(m);
            ArchivoDatos.guardarDatos(this.medicos, ARCHIVO_MEDICOS); 
            return true;
        }
        return false;
    }
    
}
