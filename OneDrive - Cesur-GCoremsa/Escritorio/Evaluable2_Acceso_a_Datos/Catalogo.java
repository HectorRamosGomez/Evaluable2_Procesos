import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Catalogo {
    private List<Videojuego> videojuegos;

    public Catalogo() {
        this.videojuegos = new ArrayList<>();
    }

    // Resto de métodos de Catalogo...
    public boolean agregarVideojuego(Videojuego videojuego) {
        if (buscarPorId(videojuego.getIdentificador()) != null) {
            return false;
        }
        return videojuegos.add(videojuego);
    }

    public boolean eliminarVideojuego(int id) {
        return videojuegos.removeIf(v -> v.getIdentificador() == id);
    }

    public Videojuego buscarPorId(int id) {
        return videojuegos.stream()
                .filter(v -> v.getIdentificador() == id)
                .findFirst()
                .orElse(null);
    }

    public void importarCSV(String filePath) throws IOException {
        videojuegos.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String linea;
            boolean primeraLinea = true;
            
            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }
                
                String[] campos = linea.split(",");
                if (campos.length >= 7) {
                    try {
                        int id = Integer.parseInt(campos[0].trim());
                        String titulo = campos[1].trim();
                        String genero = campos[2].trim();
                        String compañia = campos[3].trim();
                        int horas = Integer.parseInt(campos[5].trim());
                        boolean favorito = Boolean.parseBoolean(campos[6].trim());
                        
                        Videojuego videojuego = new Videojuego(id, titulo, genero, compañia, horas, favorito);
                        videojuegos.add(videojuego);
                    } catch (NumberFormatException e) {
                        System.err.println("Error parseando línea: " + linea);
                    }
                }
            }
        }
    }

    public Map<String, Integer> getHorasPorGenero() {
        return videojuegos.stream()
                .collect(Collectors.groupingBy(
                    Videojuego::getGenero,
                    Collectors.summingInt(Videojuego::getHorasJugadas)
                ));
    }

    public List<Videojuego> getTopNVideojuegos(int n) {
        return videojuegos.stream()
                .sorted((v1, v2) -> Integer.compare(v2.getHorasJugadas(), v1.getHorasJugadas()))
                .limit(n)
                .collect(Collectors.toList());
    }

    public List<Videojuego> getVideojuegos() {
        return new ArrayList<>(videojuegos);
    }

    public int getTotalVideojuegos() {
        return videojuegos.size();
    }

    public boolean marcarFavorito(int id) {
        Videojuego videojuego = buscarPorId(id);
        if (videojuego != null){

        }
            videojuego.setFavorito(true);
            return true;
        }
    }