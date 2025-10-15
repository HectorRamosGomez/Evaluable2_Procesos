import java.io.*;
import java.util.Map;

public class CalculadorHorasGenero {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java CalculadorHorasGenero <usuario> <rutaCatalogo>");
            return;
        }

        String usuario = args[0];
        String rutaCatalogo = args[1];
        
        try {
            Catalogo catalogo = new Catalogo();
            catalogo.importarCSV(rutaCatalogo);
            
            Map<String, Integer> horasPorGenero = catalogo.getHorasPorGenero();
            
            System.out.println("=== HORAS JUGADAS POR GÉNERO - Usuario: " + usuario + " ===");
            if (horasPorGenero.isEmpty()) {
                System.out.println("No hay datos disponibles.");
            } else {
                horasPorGenero.forEach((genero, horas) -> 
                    System.out.println(genero + ": " + horas + " horas"));
            }
                
        } catch (IOException e) {
            System.err.println("Error al procesar el catálogo: " + e.getMessage());
        }
    }
}

