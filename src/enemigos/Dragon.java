package enemigos;

import entidades.Entidad;

public class Dragon extends Enemigo{
    protected int escamas;       // protected: DragonLegendario hereda y mejora este atributo
    private   int cargaFuego;    // private: solo Dragon gestiona su fuego

    public Dragon() {
        super("Dragón Antiguo", 3, 200, 22, 12, "Élite", 120);
        this.escamas    = 8;
        this.cargaFuego = 0;
    }

    //Constructor para subclases (DragonLegendario).
    protected Dragon(String nombre, int nivel, int vidaMaxima, int ataque,
                     int defensa, int escamas) {
        super(nombre, nivel, vidaMaxima, ataque, defensa, "Legendario", 200);
        this.escamas    = escamas;
        this.cargaFuego = 0;
    }

    //Las escamas reducen el daño recibido a la mitad (ventaja en combate).
    @Override
    public void recibirDanio(int cantidad) {
        int danioMitigado = Math.max(1, (cantidad / 2) - defensa);
        vida -= danioMitigado;
        if (vida < 0) vida = 0;
        System.out.println(" Dragon" + nombre + " absorbe el golpe con sus escamas! "
                + "Recibe solo " + danioMitigado + " de daño. "
                + "Vida: " + vida + "/" + vidaMaxima);
    }

    @Override
    public void atacar(Entidad objetivo) {
        cargaFuego++;
        if (cargaFuego >= 2) {
            cargaFuego = 0;
            System.out.println("Dragon" + nombre
                    + " ESCUPE FUEGO sobre " + objetivo.getNombre() + "!");
            objetivo.recibirDanio(ataque * 2);
        } else {
            System.out.println("Dragon" + nombre
                    + " arremete con sus garras contra " + objetivo.getNombre() + "!");
            objetivo.recibirDanio(ataque);
        }
    }

    public int getEscamas() { return escamas; }
}
