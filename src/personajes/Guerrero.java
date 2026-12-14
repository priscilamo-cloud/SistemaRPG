package personajes;

import entidades.Entidad;

public class Guerrero extends Personaje {

    // Atributos exclusivos
    private int armadura;   // private: solo Guerrero aplica lógica de armadura
    private int furia;      // private: recurso interno
    private int furiaMaxima;

    public Guerrero() {
        super(
                "Priscila Patricia Martin Ortega",  // Nombre del alumno yop
                1,      // nivel
                120,    // vidaMaxima
                18,     // ataque
                10,     // defensa
                50,     // energiaMaxima (furia)
                "Golpe Devastador"
        );
        this.armadura    = 5;
        this.furia       = 0;
        this.furiaMaxima = 50;
        System.out.println("listo para el combate: Guerrero \"" + nombre + "\" listo para el combate.");
    }

    //Al recibir daño, el Guerrero acumula furia.
    @Override
    public void recibirDanio(int cantidad) {
        int danioReal = Math.max(1, cantidad - defensa - armadura);
        vida -= danioReal;
        if (vida < 0) vida = 0;

        // Acumular furia
        furia = Math.min(furiaMaxima, furia + (int)(danioReal * 0.5));
        System.out.println("  " + nombre + " recibe " + danioReal
                + " de daño (DEF:" + defensa + " + Armadura:" + armadura
                + "). Vida: " + vida + "/" + vidaMaxima
                + " | Furia: " + furia + "/" + furiaMaxima);
    }

    @Override
    public void atacar(Entidad objetivo) {
        System.out.println("listo para el combate" + nombre + " ataca a " + objetivo.getNombre()
                + " con su espada!");
        objetivo.recibirDanio(ataque);
    }

    @Override
    public void usarHabilidadEspecial(Entidad objetivo) {
        if (furia >= 30) {
            int danioEspecial = (int)(ataque * 2.5);
            furia -= 30;
            System.out.println("usar habilidad especial " + nombre + " usa GOLPE DEVASTADOR sobre "
                    + objetivo.getNombre() + "! ***");
            objetivo.recibirDanio(danioEspecial);
        } else {
            System.out.println("  " + nombre + " no tiene suficiente furia (necesita 30, tiene " + furia + ").");
        }
    }

    // Getters de atributos exclusivos
    public int getArmadura() { return armadura; }
    public int getFuria()    { return furia; }
}
