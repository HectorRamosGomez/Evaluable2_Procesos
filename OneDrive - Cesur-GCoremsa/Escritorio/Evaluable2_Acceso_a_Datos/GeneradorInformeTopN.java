import java.io.*;
import java.util.List;

public class GeneradorInformeTopN {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Uso: java GeneradorInformeTopN <usuario> <rutaCatalogo> <topN>");
            return;
        }

        String usuario = args[0];
        String rutaCatalogo = args[1];
        int topN = Integer.parseInt(args[2]);
        
        try {
            Catalogo catalogo = new Catalogo();
            catalogo.importarCSV(rutaCatalogo);
            
            List<Videojuego> topVideojuegos = catalogo.getTopNVideojuegos(topN);
            
            System.out.println("=== TOP " + topN + " VIDEOJUEGOS POR HORAS JUGADAS - Usuario: " + usuario + " ===");
            if (topVideojuegos.isEmpty()) {
                System.out.println("No hay videojuegos en el catálogo.");
            } else {
                for (int i = 0; i < topVideojuegos.size(); i++) {
                    Videojuego v = topVideojuegos.get(i);
                    System.out.println((i + 1) + ". " + v.getTitulo() + " - " + v.getHorasJugadas() + " horas");
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error al generar el informe: " + e.getMessage());
        }
    }
}
