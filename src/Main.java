import combate.SistemaCombate;
import enemigos.Dragon;
import enemigos.DragonLegendario;
import enemigos.HechiceroOscuro;
import enemigos.Orco;
import personajes.Arquero;
import personajes.Guerrero;
import personajes.Mago;
import personajes.MagoDeHielo;

public class Main {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║                   SISTEMA RPG                ║");
        System.out.println("║   Alumna: Priscila Patricia Martin Ortega    ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");

        SistemaCombate combate = new SistemaCombate();

        // ─────────────────────────────────────────────
        // COMBATE 1: Guerrero vs Orco
        // ─────────────────────────────────────────────
        System.out.println("\n ESCENARIO 1: Guerrero vs Orco Berserker");
        Guerrero guerrero = new Guerrero();
        Orco orco = new Orco();
        combate.ejecutarCombate(guerrero, orco);

        // ─────────────────────────────────────────────
        // COMBATE 2: Mago vs HechiceroOscuro
        // ─────────────────────────────────────────────
        System.out.println("\n\n ESCENARIO 2: Mago vs Hechicero Oscuro");
        Mago mago = new Mago("Gandalf el Azul");
        HechiceroOscuro hechicero = new HechiceroOscuro();
        combate.ejecutarCombate(mago, hechicero);

        // ─────────────────────────────────────────────
        // COMBATE 3: Arquero vs Dragon (polimorfismo)
        // ─────────────────────────────────────────────
        System.out.println("\n\n ESCENARIO 3: Arquero vs Dragón Antiguo");
        Arquero arquero = new Arquero("Legolas Jr.");
        Dragon dragon = new Dragon();
        combate.ejecutarCombate(arquero, dragon);

        // ─────────────────────────────────────────────
        // COMBATE 4: MagoDeHielo vs DragonLegendario
        // Demuestra los dos tercer-nivel de herencia
        // ─────────────────────────────────────────────
        System.out.println("\n\n ESCENARIO 4 (Nivel Avanzado): MagoDeHielo vs DragonLegendario");
        MagoDeHielo magoHielo = new MagoDeHielo("Elsa la Arcana");
        DragonLegendario dragonLeg = new DragonLegendario();
        combate.ejecutarCombate(magoHielo, dragonLeg);

        // ─────────────────────────────────────────────
        // Mostrar polimorfismo: array de Entidades
        // ─────────────────────────────────────────────
        System.out.println("\n\n DEMOSTRACIÓN DE POLIMORFISMO (mostrarNombre):");
        entidades.Entidad[] entidades = {
                new Guerrero(),
                new Mago("Merlin"),
                new MagoDeHielo("Ragnar"),
                new Arquero("Robin"),
                new Orco(),
                new HechiceroOscuro(),
                new Dragon(),
                new DragonLegendario()
        };
        for (entidades.Entidad e : entidades) {
            e.mostrarNombre();
        }

        System.out.println("\n Simulación completada.");
    }
    }
