package com.digi;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Scraper {

    public static void main(String[] args) {
        
        // ----------------------------------------------------
        // FASE 1: Recolección y Acceso al Dato No Estructurado
        // ----------------------------------------------------
        
        // 1. Crear el StringBuilder para construir el contenido del CSV
        StringBuilder csvData = new StringBuilder();
        csvData.append("Lista de Libros Clasicos\n"); // Cabecera del CSV
        
        try {
            // Carga el archivo HTML estático localmente
            Document doc = Jsoup.connect("https://www.educaciontrespuntocero.com/libros/clasicos-literatura-espanola/").get(); 
            
            System.out.println("Documento HTML cargado. Iniciando el scraping (Extracción de datos)...");
            
            // 2. Seleccionar todos los contenedores de producto
            Elements titulos = doc.select(".wp-block-heading"); 
            // ----------------------------------------------------
            // FASE 2: Preprocesamiento (Extracción y Limpieza)
            // Tareas del Alumno: Completar la lógica de extracción y limpieza.
            // ----------------------------------------------------
            
            for (Element libro : titulos) {
                csvData.append(libro.text()).append("\n");
            }
            
            // ----------------------------------------------------
            // FASE 3: Guardar el archivo (Resultado Estructurado)
            // ----------------------------------------------------
            System.out.println("Extracción completada.");
            FileWriter writer = new FileWriter("lista_libros_clasicos.csv");
            writer.write(csvData.toString());
            writer.close();
            System.out.println("Proceso finalizado con éxito.");
            
        } catch (IOException e) {
            System.err.println("Error al acceder al archivo index.html o al escribir el CSV.");
            e.printStackTrace();
        }
    }
}