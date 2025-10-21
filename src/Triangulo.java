// Importamos la clase LocalDateTime para mostrar la fecha y hora
import java.time.LocalDateTime;

public class Triangulo {
    public static void main(String[] args) {
        try {
            // Comprobamos que se ha pasado un argumento
            if (args.length == 0) {
                System.out.println("Se requiere un argumento");
                return;
            }

            int filas = Integer.parseInt(args[0]);

            // Mostramos fecha de inicio
            System.out.println("Inicio del proceso: " + LocalDateTime.now());

            // Generamos el triángulo
            for (int i = filas; i >= 1; i--) {
                for (int n = 1; n <= i; n++) {
                    System.out.print(n);
                }
                System.out.println();

                // Pausa para ralentizar la ejecución y observar en el Administrador de tareas
                Thread.sleep(1000);
            }

            // Mostramos fecha de finalización
            System.out.println("Fin del proceso: " + LocalDateTime.now());

        } catch (NumberFormatException e) {
            System.out.println("Error: el argumento debe ser un número entero.");
        } catch (InterruptedException e) {
            System.out.println("El proceso fue interrumpido: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
}