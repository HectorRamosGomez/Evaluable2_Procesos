import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class MenuMultiproceso {
    private static Catalogo catalogo;
    private static int usuarioId;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        catalogo = new Catalogo();
        
        System.out.println("=== SISTEMA MULTIPROCESO DE VIDEOJUEGOS ===");
        System.out.print("Introduce tu ID de usuario: ");
        usuarioId = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        
        boolean salir = false;
        
        while (!salir) {
            mostrarMenu();
            String opcion = scanner.nextLine();
            
            switch (opcion) {
                case "1":
                    importarCSV(scanner);
                    break;
                case "2":
                    marcarFavorito(scanner);
                    break;
                case "3":
                    ejecutarTareasSecuenciales(scanner);
                    break;
                case "4":
                    ejecutarTareasParalelo(scanner);
                    break;
                case "5":
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida, inténtalo de nuevo.");
            }
        }
    }
    
    private static void mostrarMenu() {
        System.out.println("\n===== MENÚ MULTIPROCESO =====");
        System.out.println("1. Importar CSV y cargar catálogo en memoria");
        System.out.println("2. Marcar videojuego como favorito por ID");
        System.out.println("3. Ejecutar tareas multiproceso (secuencial)");
        System.out.println("4. Ejecutar tareas en paralelo (informe + backup)");
        System.out.println("5. Salir");
        System.out.print("> ");
    }
    
    private static void importarCSV(Scanner scanner) {
        String rutaCSV = "Users" + File.separator + usuarioId + File.separator + "VideoGames.csv";
        File archivo = new File(rutaCSV);
        
        if (!archivo.exists()) {
            System.out.println("El archivo CSV no existe: " + rutaCSV);
            return;
        }
        
        try {
            catalogo.importarCSV(rutaCSV);
            System.out.println("Catálogo importado correctamente. Total de videojuegos: " + catalogo.getTotalVideojuegos());
        } catch (IOException e) {
            System.out.println("Error al importar el CSV: " + e.getMessage());
        }
    }
    
    private static void marcarFavorito(Scanner scanner) {
        if (catalogo.getTotalVideojuegos() == 0) {
            System.out.println("Primero debes importar un catálogo.");
            return;
        }
        
        System.out.print("Introduce el ID del videojuego a marcar como favorito: ");
        try {
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            if (catalogo.marcarFavorito(id)) {
                System.out.println("Videojuego marcado como favorito correctamente.");
            } else {
                System.out.println("No se encontró un videojuego con ese ID.");
            }
        } catch (InputMismatchException e) {
            System.out.println("ID debe ser un número.");
            scanner.nextLine(); // Limpiar buffer incorrecto
        }
    }
    
    private static void ejecutarTareasSecuenciales(Scanner scanner) {
        if (catalogo.getTotalVideojuegos() == 0) {
            System.out.println("Primero debes importar un catálogo.");
            return;
        }
        
        System.out.print("Introduce el valor de N para el top N: ");
        try {
            int topN = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            // 1. Calcular horas por género
            ejecutarCalculadorHorasGenero();
            
            // 2. Generar informe top N
            ejecutarGeneradorInformeTopN(topN);
            
            // 3. Crear copia de seguridad
            ejecutarCopiaSeguridad();
            
        } catch (InputMismatchException e) {
            System.out.println("N debe ser un número.");
            scanner.nextLine(); // Limpiar buffer incorrecto
        }
    }
    
    private static void ejecutarTareasParalelo(Scanner scanner) {
        if (catalogo.getTotalVideojuegos() == 0) {
            System.out.println("Primero debes importar un catálogo.");
            return;
        }
        
        System.out.print("Introduce el valor de N para el top N: ");
        try {
            int topN = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            System.out.println("Ejecutando tareas en paralelo...");
            
            // Crear executor para ejecutar en paralelo
            ExecutorService executor = Executors.newFixedThreadPool(2);
            
            // Ejecutar informe y backup en paralelo
            Future<?> futuroInforme = executor.submit(() -> ejecutarGeneradorInformeTopN(topN));
            Future<?> futuroBackup = executor.submit(() -> ejecutarCopiaSeguridad());
            
            // Esperar a que ambas tareas terminen
            try {
                futuroInforme.get();
                futuroBackup.get();
                System.out.println("Tareas en paralelo completadas.");
            } catch (InterruptedException | ExecutionException e) {
                System.out.println("Error en ejecución paralela: " + e.getMessage());
            }
            
            executor.shutdown();
            
        } catch (InputMismatchException e) {
            System.out.println("N debe ser un número.");
            scanner.nextLine(); // Limpiar buffer incorrecto
        }
    }
    
    private static void ejecutarCalculadorHorasGenero() {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                "java", "CalculadorHorasGenero",
                String.valueOf(usuarioId),
                "Users" + File.separator + usuarioId + File.separator + "VideoGames.csv"
            );
            
            Process process = pb.start();
            int exitCode = process.waitFor();
            
            if (exitCode == 0) {
                System.out.println("Cálculo de horas por género completado.");
            }
            
        } catch (IOException | InterruptedException e) {
            System.out.println("Error ejecutando CalculadorHorasGenero: " + e.getMessage());
        }
    }
    
    private static void ejecutarGeneradorInformeTopN(int topN) {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                "java", "GeneradorInformeTopN",
                String.valueOf(usuarioId),
                "Users" + File.separator + usuarioId + File.separator + "VideoGames.csv",
                String.valueOf(topN)
            );
            
            Process process = pb.start();
            int exitCode = process.waitFor();
            
            if (exitCode == 0) {
                System.out.println("Generación de informe top " + topN + " completada.");
            }
            
        } catch (IOException | InterruptedException e) {
            System.out.println("Error ejecutando GeneradorInformeTopN: " + e.getMessage());
        }
    }
    
    private static void ejecutarCopiaSeguridad() {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                "java", "CopiaSeguridad",
                String.valueOf(usuarioId),
                "Users" + File.separator + usuarioId + File.separator + "VideoGames.csv"
            );
            
            Process process = pb.start();
            int exitCode = process.waitFor();
            
            if (exitCode == 0) {
                System.out.println("Copia de seguridad completada.");
            }
            
        } catch (IOException | InterruptedException e) {
            System.out.println("Error ejecutando CopiaSeguridad: " + e.getMessage());
        }
    }
}
