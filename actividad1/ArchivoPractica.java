package actividad1;

import java.io.*;
import java.util.*;

public class ArchivoPractica {

    public static void crearArchivo(String nombreArchivo) {
        File archivo = new File(nombreArchivo);
        try {
            if (archivo.createNewFile()) {
                System.out.println("Archivo creado, mire en archivos");
            } else {
                System.out.println("El archivo tiene el mismo nombre que uno creado anteriormente, no se pudo crear");
            }
        } catch (IOException e) {
            System.out.println("error: " + e.getMessage());
        }
    }

   public static void escribirArchivo(String nombreArchivo, String[] lineas) {

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo));

            for (String linea : lineas) {
                writer.write(linea);
                writer.newLine();
            }

            writer.close();
            System.out.println("Archivo escrito correctamente.");
            

        } catch (IOException e) {
            System.out.println("Error al escribir.");
        
        }
    }

    public static void anexarArchivo(String nombreArchivo, String[] lineas) {

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo, true));

            for (String linea : lineas) {
                writer.write(linea);
                writer.newLine();
            }

            writer.close();
            System.out.println("Datos anexados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al anexar.");
           
        }
    }

    public static void leerArchivo(String nombreArchivo) {
        try {
            BufferedReader lee = new BufferedReader(new FileReader(nombreArchivo));

            String lineaTexto;

            System.out.println("contenido es el siguiente: ");
            while((lineaTexto = lee.readLine()) != null) {
                System.out.println(lineaTexto);
            }

            lee.close();
            
        } catch (IOException e) {
            System.out.println("error: " + e.getMessage());
        }
    }

    public static void borrarArchivo(String nombreArchivo) {

        File archivo = new File(nombreArchivo);

        archivo.delete();

    }

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        
        String nombre = "estudiantes.txt";

        crearArchivo(nombre);

  
        String[] estudiantes = {
                "aa",
                "vv",
                "c"
        };

        escribirArchivo(nombre, estudiantes);

        leerArchivo(nombre);

  
        String[] nuevos = {
                "d",
                "Laa"
        };

        anexarArchivo(nombre, nuevos);

      
        leerArchivo(nombre);
        
        System.out.println("si quiere eliminar el archivo escriba 1");

       int numero = sc.nextInt();  
       
        if (numero == 1) {
            System.out.println("eliminado el archivo");
            borrarArchivo(nombre);
        }
        else{
            System.out.println("salio del programa");
        }
       
       
    }
    
    
   
    
    
    

}

