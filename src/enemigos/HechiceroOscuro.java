package enemigos;

import entidades.Entidad;

public class HechiceroOscuro extends Enemigo{
    private int turnoActual;      // private: contador interno de turnos
    private int poderOscuro;      // private: multiplicador mágico

    public HechiceroOscuro() {
        super("Hechicero Oscuro", 2, 70, 16, 3, "Mágico", 60);
        this.turnoActual = 0;
        this.poderOscuro = 20;
    }

    //Ataque normal o maldición cada 3 turnos.

    @Override
    public void atacar(Entidad objetivo) {
        turnoActual++;
        if (turnoActual % 3 == 0) {
            // Maldición de drenaje
            int drenaje = poderOscuro;
            System.out.println(" " + nombre
                    + " lanza MALDICIÓN DE DRENAJE sobre " + objetivo.getNombre()
                    + " y absorbe " + drenaje + " de vida!");
            objetivo.recibirDanio(ataque + drenaje);
            vida = Math.min(vidaMaxima, vida + drenaje / 2);
        } else {
            System.out.println("ha sido derrotado" + nombre
                    + " lanza un rayo oscuro sobre " + objetivo.getNombre() + "!");
            objetivo.recibirDanio(ataque);
        }
    }

    public int getPoderOscuro() { return poderOscuro; }
}
