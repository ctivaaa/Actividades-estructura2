import java.io.*;
 
public class LeeCSV {
    public static void main(String[] args) {
        String rutaArchivo = "datos.csv";
 
        int notaAlta = 0;   
        int sumaEdades = 0;         
        int totalEstudiantes = 0;   
 
        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
 
            br.readLine();
 
            while ((linea = br.readLine()) != null) {
                String[] columnas = linea.split(",");
 
                // columnas: [0]=Nombre, [1]=Edad, [2]=Nota
                int edad = Integer.parseInt(columnas[1].trim());
                int nota = Integer.parseInt(columnas[2].trim());
 
                if (nota >= 90) {
                    notaAlta ++;
                }
 
                sumaEdades += edad;
                totalEstudiantes++;
            }

            double promedioEdad = (double) sumaEdades / totalEstudiantes;
 
            // Resultados
            System.out.println("Estudiantes con nota >= 90: " + notaAlta);
            System.out.println("Promedio de edad: " + promedioEdad);
 
        } catch (IOException e) {
            System.out.println("Error al leer el archivo CSV: " + e.getMessage());
        }
    }
}