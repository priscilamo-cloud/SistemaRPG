package combate;

import entidades.Entidad;
import enemigos.Enemigo;
import personajes.Personaje;

public class SistemaCombate {
    public boolean ejecutarCombate(Personaje heroe, Enemigo enemigo) {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("  ⚔  INICIO DE COMBATE  ⚔");
        System.out.println("  " + heroe.getNombre() + "  vs  " + enemigo.getNombre());
        System.out.println("═".repeat(50));

        heroe.mostrarEstado();
        enemigo.mostrarEstado();

        int turno = 1;

        while (heroe.estaVivo() && enemigo.estaVivo()) {
            System.out.println("\n--- TURNO " + turno + " ---");

            // Turno del héroe
            System.out.println("[Héroe]");
            // Usar habilidad especial cada 3 turnos
            if (turno % 3 == 0) {
                heroe.usarHabilidadEspecial(enemigo);
            } else {
                heroe.atacar(enemigo);
            }

            // Verificar si el enemigo cayó
            if (!enemigo.estaVivo()) break;

            // Turno del enemigo
            System.out.println("[Enemigo]");
            enemigo.atacar(heroe);

            // Usar poción si vida crítica
            if (heroe.getVida() < heroe.getVidaMaxima() * 0.25) {
                heroe.usarObjeto();
            }

            turno++;
        }

        System.out.println("\n" + "═".repeat(50));
        if (!enemigo.estaVivo()) {
            enemigo.soltarRecompensa();
            heroe.ganarExperiencia(enemigo.getRecompensaExperiencia());
            System.out.println(" " + heroe.getNombre() + " ha ganado el combate!");
            System.out.println("═".repeat(50));
            return true;
        } else {
            System.out.println(" " + heroe.getNombre() + " ha sido derrotado...");
            System.out.println("═".repeat(50));
            return false;
        }
    }
}
