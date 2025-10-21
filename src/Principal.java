//Importamos las librerias necesarias para manejar archivos y excepciones
import java.io.*;
// Clase principal que lanza los procesos
public class Principal {
    public static void main(String[] args) {
        // Ruta de compilación (ajusta según tu entorno)
        String ruta = "C:\\Users\\Santiago\\Desktop\\Curso 2º DAM\\Programacion multiproceso\\Tema 1\\ActividadEvalucionU1\\out\\production\\ActividadEvalucionU1";

        // Creamos los tres procesos con argumentos distintos
        ProcessBuilder p1 = new ProcessBuilder("java", "-cp", ruta, "Triangulo", "5");
        ProcessBuilder p2 = new ProcessBuilder("java", "-cp", ruta, "Triangulo", "7");
        ProcessBuilder p3 = new ProcessBuilder("java", "-cp", ruta, "Triangulo", "9");

        // Redirigimos la salida a ficheros independientes
        p1.redirectOutput(new File("triangulo5.txt"));
        p2.redirectOutput(new File("triangulo7.txt"));
        p3.redirectOutput(new File("triangulo9.txt"));

        try {
            // Iniciamos los procesos de forma concurrente
            p1.start();
            p2.start();
            p3.start();

            System.out.println("Procesos lanzados correctamente. Revisa los archivos de salida.");

        } catch (IOException e) {
            System.out.println("Error al iniciar los procesos: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}