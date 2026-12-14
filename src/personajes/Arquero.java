package personajes;

import entidades.Entidad;

public class Arquero extends Personaje {
    private int precision;
    private int flechas;

    public Arquero(String nombre) {
        super(
                nombre,
                1,      // nivel
                90,     // vidaMaxima
                15,     // ataque
                6,      // defensa
                60,     // energiaMaxima
                "Lluvia de Flechas"
        );
        this.precision = 75;
        this.flechas   = 20;
        System.out.println(" Arquero \"" + nombre + "\" listo para el combate.");
    }

    //Ataque normal con posibilidad de golpe crítico.
    @Override
    public void atacar(Entidad objetivo) {
        if (flechas <= 0) {
            System.out.println(" " + nombre + " no tiene flechas. ¡Ataca cuerpo a cuerpo!");
            objetivo.recibirDanio(ataque / 2);
            return;
        }
        flechas--;
        // Crítico basado en precisión
        boolean critico = (int)(Math.random() * 100) < precision;
        int danio = critico ? (int)(ataque * 1.8) : ataque;
        System.out.println(" Arquero listo para el combate " + nombre + (critico ? " ¡DISPARO CRÍTICO!" : " dispara una flecha")
                + " a " + objetivo.getNombre() + "! (Flechas restantes: " + flechas + ")");
        objetivo.recibirDanio(danio);
    }

    @Override
    public void usarHabilidadEspecial(Entidad objetivo) {
        int flechasNecesarias = 3;
        if (flechas >= flechasNecesarias) {
            flechas -= flechasNecesarias;
            System.out.println("usar habilidad especial" + nombre + " usa LLUVIA DE FLECHAS sobre "
                    + objetivo.getNombre() + "! ***");

            // Tres impactos simultáneos
            for (int i = 0; i < 3; i++) {
                objetivo.recibirDanio((int)(ataque * 0.8));
            }
        } else {
            System.out.println("  " + nombre + " no tiene suficientes flechas (necesita 3).");
        }
    }

    public int getPrecision() { return precision; }
    public int getFlechas()   { return flechas; }
}
