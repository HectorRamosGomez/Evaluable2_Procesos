import java.io.*;
import java.nio.file.*;

public class CopiaSeguridad {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Uso: java CopiaSeguridad <usuario> <rutaCatalogo>");
            return;
        }

        String usuario = args[0];
        String rutaCatalogo = args[1];
        
        try {
            // Crear directorio backup si no existe
            Path directorioBackup = Paths.get("Users", usuario, "backup");
            Files.createDirectories(directorioBackup);
            
            // Generar nombre de archivo con timestamp
            String timestamp = String.valueOf(System.currentTimeMillis());
            String nombreBackup = "VideoGames_backup_" + timestamp + ".csv";
            Path rutaBackup = directorioBackup.resolve(nombreBackup);
            
            // Copiar archivo
            Files.copy(Paths.get(rutaCatalogo), rutaBackup, StandardCopyOption.REPLACE_EXISTING);
            
            System.out.println("Copia de seguridad creada: " + rutaBackup);
            
        } catch (IOException e) {
            System.err.println("Error al crear copia de seguridad: " + e.getMessage());
        }
    }
}
