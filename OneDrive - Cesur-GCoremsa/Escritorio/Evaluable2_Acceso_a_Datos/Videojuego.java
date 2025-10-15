import java.io.Serializable;

public class Videojuego implements Serializable {
    private static final long serialVersionUID = 1L;

    private int identificador;
    private String titulo;
    private String genero;
    private String compañia;
    private int horasJugadas;
    private boolean favorito;

    public Videojuego(int identificador, String titulo, String genero, String compañia, int horasJugadas, boolean favorito) {
        this.identificador = identificador;
        this.titulo = titulo;
        this.genero = genero;
        this.compañia = compañia;
        this.horasJugadas = horasJugadas;
        this.favorito = favorito;
    }

    // Getters y Setters
    public int getIdentificador() { return identificador; }
    public void setIdentificador(int identificador) { this.identificador = identificador; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public String getCompañia() { return compañia; }
    public void setCompañia(String compañia) { this.compañia = compañia; }
    public int getHorasJugadas() { return horasJugadas; }
    public void setHorasJugadas(int horasJugadas) { this.horasJugadas = horasJugadas; }
    public boolean isFavorito() { return favorito; }
    public void setFavorito(boolean favorito) { this.favorito = favorito; }

    @Override
    public String toString() {
        return String.format("ID: %d, Título: %s, Género: %s, Compañía: %s, Horas: %d, Favorito: %s",
                identificador, titulo, genero, compañia, horasJugadas, favorito ? "Sí" : "No");
    }
}