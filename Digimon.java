public class Digimon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private Digievolucion digievolucion;
    private boolean usado;
    private int buffTemporal = 0;
    private int rondasBuffRestantes = 0; // Para controlar duración del buff

    public Digimon(String nombre, String tipo, int ataque, int defensa, Digievolucion digievolucion) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.digievolucion = digievolucion;
        this.usado = false;
    }

    public boolean usarHabilidad(Digimon enemigo) {
        if (digievolucion.activar()) {
            String efecto = digievolucion.getEfecto();
            int cantidad = digievolucion.getCantidad();

            if (efecto.equalsIgnoreCase("atk")) {
                buffTemporal += cantidad;
                rondasBuffRestantes = 2; // Ronda actual y siguiente
            } else if (efecto.equalsIgnoreCase("def")) {
                defensa += cantidad;
                rondasBuffRestantes = 2;
            } else if (efecto.equalsIgnoreCase("daño")) {
                enemigo.reducirAtaque(cantidad);
            }
            return true;
        }
        return false;
    }

    public int calcularPoderContra(Digimon oponente) {
        int efectoTipo = obtenerModificadorTipo(this.tipo, oponente.getTipo());
        return ataque + buffTemporal + efectoTipo;
    }

    private int obtenerModificadorTipo(String atacante, String defensor) {
        if (atacante.equalsIgnoreCase("Fuego") && defensor.equalsIgnoreCase("Planta")) return 20;
        if (atacante.equalsIgnoreCase("Planta") && defensor.equalsIgnoreCase("Agua")) return 20;
        if (atacante.equalsIgnoreCase("Agua") && defensor.equalsIgnoreCase("Fuego")) return 20;
        if (atacante.equalsIgnoreCase("Eléctrico") && defensor.equalsIgnoreCase("Agua")) return 20;

        if (atacante.equalsIgnoreCase("Fuego") && defensor.equalsIgnoreCase("Agua")) return -10;
        if (atacante.equalsIgnoreCase("Agua") && defensor.equalsIgnoreCase("Planta")) return -10;
        if (atacante.equalsIgnoreCase("Planta") && defensor.equalsIgnoreCase("Fuego")) return -10;

        return 0; // Neutral
    }

    public void reducirAtaque(int cantidad) {
        ataque -= cantidad;
    }

    public void setUsado(boolean usado) {
        this.usado = usado;
    }

    public boolean fueUsado() {
        return usado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public Digievolucion getDigievolucion() {
        return digievolucion;
    }

    public void resetBuffTemporal() {
        if (rondasBuffRestantes > 0) {
            rondasBuffRestantes--;
        }
        if (rondasBuffRestantes == 0) {
            buffTemporal = 0;
        }
    }
    
    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }
}

