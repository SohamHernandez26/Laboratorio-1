import java.util.ArrayList;
import java.util.List;

public class Entrenador {
    private String nombre;
    private List<Digimon> digimones;

    public Entrenador(String nombre) {
        this.nombre = nombre;
        this.digimones = new ArrayList<>();
    }

    public void agregarDigimon(Digimon d) {
        if (digimones.size() < 3) {
            digimones.add(d);
        }
    }

    public Digimon elegirDigimon() {
        for (Digimon d : digimones) {
            if (!d.fueUsado()) {
                d.setUsado(true);
                return d;
            }
        }
        return null; // Todos fueron usados
    }

    public String getNombre() {
        return nombre;
    }

    public List<Digimon> getDigimones() {
        return digimones;
    }

    public void resetearDigimones() {
        for (Digimon d : digimones) {
            d.setUsado(false);
            d.resetBuffTemporal();
        }
    }
}
