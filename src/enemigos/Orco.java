package enemigos;

import entidades.Entidad;

public class Orco extends Enemigo{
    private int rabia;  // private: interna única del Orco

    public Orco() {
        super("Orco Berserker", 1, 80, 14, 6, "Físico", 40);
        this.rabia = 0;
    }

    //Lógica especial: si el Orco tiene menos del 30% de vida,
    //entra en estado de rabia y duplica su ataque.

    @Override
    public void atacar(Entidad objetivo) {
        int ataqueReal = ataque;
        if (vida < vidaMaxima * 0.30) {
            rabia = 1;
            ataqueReal = (int)(ataque * 2.0);
            System.out.println("¡El Orco entra en estado de RABIA!");
        }
        System.out.println("  🗡  " + nombre + " golpea brutalmente a "
                + objetivo.getNombre() + "!");
        objetivo.recibirDanio(ataqueReal);
    }

    public int getRabia() { return rabia; }
}
