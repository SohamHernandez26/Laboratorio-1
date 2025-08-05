import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear digievoluciones
        Digievolucion megaAtk = new Digievolucion("Adult", "atk", 15, 30);
        Digievolucion megaDef = new Digievolucion("Mega", "def", 20, 30);
        Digievolucion ultimateDmg = new Digievolucion("Ultimate", "daño", 10, 30);

        // Crear digimones para jugador 1
        Digimon agumon = new Digimon("Agumon", "Fuego", 50, 30, megaAtk);
        Digimon gabumon = new Digimon("Gabumon", "Agua", 45, 35, megaDef);
        Digimon palmon = new Digimon("Palmon", "Planta", 40, 40, ultimateDmg);

        // Crear digimones para jugador 2
        Digimon elecmon = new Digimon("Elecmon", "Eléctrico", 48, 32, megaAtk);
        Digimon tortomon = new Digimon("Tortomon", "Agua", 42, 38, megaDef);
        Digimon leafmon = new Digimon("Leafmon", "Planta", 44, 33, ultimateDmg);

        // Crear entrenadores
        Entrenador entrenador1 = new Entrenador("Entrenador 1");
        entrenador1.agregarDigimon(agumon);
        entrenador1.agregarDigimon(gabumon);
        entrenador1.agregarDigimon(palmon);

        Entrenador entrenador2 = new Entrenador("Entrenador 2");
        entrenador2.agregarDigimon(elecmon);
        entrenador2.agregarDigimon(tortomon);
        entrenador2.agregarDigimon(leafmon);

        int rondasGanadas1 = 0;
        int rondasGanadas2 = 0;

        System.out.println("¡Comienza la batalla entre " + entrenador1.getNombre() + " y " + entrenador2.getNombre() + "!\n");

        for (int ronda = 1; ronda <= 4; ronda++) {
            System.out.println("----- RONDA " + ronda + " -----");

            Digimon d1 = elegirDigimonUsuario(entrenador1, sc);
            Digimon d2 = elegirDigimonUsuario(entrenador2, sc);

            System.out.println(entrenador1.getNombre() + " eligió a " + d1.getNombre());
            System.out.println(entrenador2.getNombre() + " eligió a " + d2.getNombre());

            // Decide acción jugador 1
            boolean accion1 = decidirAccion(d1, d2, sc, entrenador1.getNombre());

            // Decide acción jugador 2
            boolean accion2 = decidirAccion(d2, d1, sc, entrenador2.getNombre());

            int poder1 = d1.calcularPoderContra(d2);
            int poder2 = d2.calcularPoderContra(d1);

            System.out.println(d1.getNombre() + " tiene un poder total de: " + poder1);
            System.out.println(d2.getNombre() + " tiene un poder total de: " + poder2);

            if (poder1 > poder2) {
                rondasGanadas1++;
                System.out.println(entrenador1.getNombre() + " gana la ronda.\n");
            } else if (poder2 > poder1) {
                rondasGanadas2++;
                System.out.println(entrenador2.getNombre() + " gana la ronda.\n");
            } else {
                System.out.println("¡Empate en la ronda!\n");
            }

            d1.resetBuffTemporal();
            d2.resetBuffTemporal();

            d1.setUsado(true);
            d2.setUsado(true);
        }

        System.out.println("===== RESULTADO FINAL =====");
        System.out.println(entrenador1.getNombre() + ": " + rondasGanadas1 + " rondas ganadas");
        System.out.println(entrenador2.getNombre() + ": " + rondasGanadas2 + " rondas ganadas");

        if (rondasGanadas1 > rondasGanadas2) {
            System.out.println("¡" + entrenador1.getNombre() + " es el ganador!");
        } else if (rondasGanadas2 > rondasGanadas1) {
            System.out.println("¡" + entrenador2.getNombre() + " es el ganador!");
        } else {
            System.out.println("¡Empate total!");
        }

        sc.close();
    }

    private static Digimon elegirDigimonUsuario(Entrenador entrenador, Scanner sc) {
        List<Digimon> digimones = entrenador.getDigimones();
        System.out.println(entrenador.getNombre() + ", elige un Digimon que no hayas usado:");

        for (int i = 0; i < digimones.size(); i++) {
            Digimon d = digimones.get(i);
            if (!d.fueUsado()) {
                System.out.printf("%d) %s (Tipo: %s, Ataque: %d, Defensa: %d, Digievolución: %s)\n",
                        i + 1, d.getNombre(), d.getTipo(), d.getAtaque(),
                        d.getDefensa(), d.getDigievolucion().getNombre());

            }
        }

        int opcion = 0;
        while (true) {
            System.out.print("Número del Digimon: ");
            opcion = sc.nextInt();
            if (opcion >= 1 && opcion <= digimones.size()) {
                Digimon elegido = digimones.get(opcion - 1);
                if (!elegido.fueUsado()) {
                    return elegido;
                }
            }
            System.out.println("Opción inválida o Digimon ya usado. Intenta de nuevo.");
        }
    }

    private static boolean decidirAccion(Digimon atacante, Digimon enemigo, Scanner sc, String nombreEntrenador) {
        System.out.println(nombreEntrenador + ", ¿qué deseas hacer con " + atacante.getNombre() + "?");
        System.out.println("1) Atacar");
        System.out.println("2) Usar habilidad especial");

        int opcion;
        while (true) {
            System.out.print("Elige 1 o 2: ");
            opcion = sc.nextInt();
            if (opcion == 1) {
                System.out.println(atacante.getNombre() + " decide atacar.");
                return false;
            } else if (opcion == 2) {
                boolean activo = atacante.usarHabilidad(enemigo);
                if (activo) {
                    System.out.println("¡" + atacante.getNombre() + " activa su digievolución: " +
                            atacante.getDigievolucion().getNombre() + "!");
                } else {
                    System.out.println("La habilidad no se activó.");
                }
                return true;
            }
            System.out.println("Opción inválida, intenta de nuevo.");
        }
    }
}

