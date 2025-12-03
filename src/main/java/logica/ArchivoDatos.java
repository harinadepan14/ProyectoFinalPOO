/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import java.io.*;
import java.util.ArrayList;

public class ArchivoDatos {


    public static void guardarDatos(ArrayList<?> lista, String nombreArchivo) {
        try {

            FileOutputStream archivo = new FileOutputStream(nombreArchivo);
            ObjectOutputStream salida = new ObjectOutputStream(archivo);
            

            salida.writeObject(lista);
            
            salida.close();
            archivo.close();
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo " + nombreArchivo + ": " + e.getMessage());
        }
    }


    public static ArrayList<?> cargarDatos(String nombreArchivo) {
        ArrayList<?> lista = new ArrayList<>();
        try {
            FileInputStream archivo = new FileInputStream(nombreArchivo);
            ObjectInputStream entrada = new ObjectInputStream(archivo);
            
            lista = (ArrayList<?>) entrada.readObject();
            
            entrada.close();
            archivo.close();
        } catch (FileNotFoundException e) {
            System.out.println("Archivo " + nombreArchivo + " no encontrado. Se creará uno nuevo.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar el archivo " + nombreArchivo + ": " + e.getMessage());
        }
        return lista;
    }
}
