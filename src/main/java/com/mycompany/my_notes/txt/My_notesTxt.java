/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.my_notes.txt;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author PC-PR
 */
public class My_notesTxt {
  // Nombre del archivo de la tarea de la 16.
    private static final String NOMBRE_ARCHIVO = "my_notes.txt"; 

    public static void main(String[] args) { 
        
        //------------INSTRUCCIONES DE LA TAREA 16---------------
        // --- 1. Escritura de Archivo de Texto ---
        escribirNotas();
        
        // --- 2. Lectura de Archivo de Texto ---
        leerNotas();
        
        // --- 3. Cierre de Archivos ---
    
    }
    
    
    /**
     * Crea el archivo 'my_notes.txt' y escribe al menos tres líneas de notas personales.
     */
    public static void escribirNotas() {
        System.out.println("Iniciando ESCRITURA: " + NOMBRE_ARCHIVO);

        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(NOMBRE_ARCHIVO))) {
            
            // Escribe al menos tres líneas de notas personales
            bw.write("Tarea: Trabajo con Archivos de Texto en Python.");
            bw.newLine(); // Salto de línea
            
            bw.write("1. Escritura de Archivo de Texto.");
            bw.newLine();
            
            bw.write("2.Lectura de Archivo de Texto.");
            bw.newLine();
            
            bw.write("3. Asegúrate de cerrar el archivo my_notes.txt después de realizar las operaciones necesarias.");

            System.out.println("   -> Escritura completada.");

        } catch (IOException e) {
            System.err.println("ERROR: Existe un fallo al escribir en el archivo. Detalle: " + e.getMessage());
        }
    }
    
    // ----------------------------------------------------------------------

    /**
     * Abre el archivo 'my_notes.txt', lee su contenido línea por línea y lo muestra en la consola.
     */
    public static void leerNotas() {
        System.out.println("Contenido de " + NOMBRE_ARCHIVO + " (Lectura Línea por Línea):");

        // Usamos try-with-resources para garantizar el cierre automático de BufferedReader y FileReader.
        try (BufferedReader br = new BufferedReader(new FileReader(NOMBRE_ARCHIVO))) {
            
            String linea;
            
            // Leemos el archivo línea por línea utilizando br.readLine()
            while ((linea = br.readLine()) != null) {
                // Muestra en la consola cada línea leída.
                System.out.println("   > " + linea); 
            }
            
            System.out.println("Lectura completa.");

        } catch (IOException e) {
            System.err.println("ERROR: Existe un fallo al leer el archivo. Detalle: " + e.getMessage());
        }
    }
}
