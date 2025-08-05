public class Batalla {
    private Entrenador jugador1;
    private Entrenador jugador2;
    private int rondasGanadas1;
    private int rondasGanadas2;
    private int rondaActual;

    public Batalla(Entrenador jugador1, Entrenador jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.rondasGanadas1 = 0;
        this.rondasGanadas2 = 0;
        this.rondaActual = 1;
    }

    public void iniciar() {
        System.out.println("¡Comienza la batalla entre " + jugador1.getNombre() + " y " + jugador2.getNombre() + "!\n");

        for (int i = 0; i < 4; i++) {
            System.out.println("----- RONDA " + rondaActual + " -----");

            Digimon d1 = jugador1.elegirDigimon();
            Digimon d2 = jugador2.elegirDigimon();

            if (d1 == null || d2 == null) {
                System.out.println("No hay suficientes Digimon disponibles para continuar.");
                break;
            }

            System.out.println(jugador1.getNombre() + " elige a " + d1.getNombre());
            System.out.println(jugador2.getNombre() + " elige a " + d2.getNombre());

            // Intentar usar habilidades especiales
            boolean habilidad1 = d1.usarHabilidad(d2);
            boolean habilidad2 = d2.usarHabilidad(d1);

            if (habilidad1) {
                System.out.println("¡" + d1.getNombre() + " activa su digievolución: " + d1.getDigievolucion().getNombre() + "!");
            }
            if (habilidad2) {
                System.out.println("¡" + d2.getNombre() + " activa su digievolución: " + d2.getDigievolucion().getNombre() + "!");
            }

            int poder1 = d1.calcularPoderContra(d2);
            int poder2 = d2.calcularPoderContra(d1);

            System.out.println(d1.getNombre() + " tiene un poder total de: " + poder1);
            System.out.println(d2.getNombre() + " tiene un poder total de: " + poder2);

            if (poder1 > poder2) {
                rondasGanadas1++;
                System.out.println(jugador1.getNombre() + " gana la ronda.\n");
            } else if (poder2 > poder1) {
                rondasGanadas2++;
                System.out.println(jugador2.getNombre() + " gana la ronda.\n");
            } else {
                System.out.println("¡Empate en la ronda!\n");
            }

            // Reducir duración de buffs
            d1.resetBuffTemporal();
            d2.resetBuffTemporal();

            rondaActual++;
        }

        determinarGanador();
    }

    private void determinarGanador() {
        System.out.println("===== RESULTADO FINAL =====");
        System.out.println(jugador1.getNombre() + ": " + rondasGanadas1 + " rondas ganadas");
        System.out.println(jugador2.getNombre() + ": " + rondasGanadas2 + " rondas ganadas");

        if (rondasGanadas1 > rondasGanadas2) {
            System.out.println("¡" + jugador1.getNombre() + " es el ganador!");
        } else if (rondasGanadas2 > rondasGanadas1) {
            System.out.println("¡" + jugador2.getNombre() + " es el ganador!");
        } else {
            System.out.println("¡Empate total!");
        }
    }
}
