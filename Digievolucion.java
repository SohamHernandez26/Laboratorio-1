public class Digievolucion {
    private String nombre;
    private String efecto; // "atk", "def", "daño"
    private int cantidad;
    private int probabilidad; // entre 0 y 100

    public Digievolucion(String nombre, String efecto, int cantidad, int probabilidad) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.cantidad = cantidad;
        this.probabilidad = probabilidad;
    }

    public boolean activar() {
        int random = (int) (Math.random() * 100);
        return random < probabilidad;
    }

    public String getEfecto() {
        return efecto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getNombre() {
        return nombre;
    }
}
