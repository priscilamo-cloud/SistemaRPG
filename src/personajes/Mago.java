package personajes;

import entidades.Entidad;

public class Mago extends Personaje {
    private int mana;
    private int manaMaxima;
    private int poderMagico;

    public Mago(String nombre) {
        super(
                nombre,
                1,      // nivel
                80,     // vidaMaxima (más frágil)
                12,     // ataque base
                4,      // defensa baja
                100,    // energiaMaxima (mana)
                "Tormenta Arcana"
        );
        this.mana       = 100;
        this.manaMaxima = 100;
        this.poderMagico = 25;
        System.out.println(" Mago \"" + nombre + "\" listo para el combate.");
    }

    @Override
    public void atacar(Entidad objetivo) {
        System.out.println(" Mago listo para el combate " + nombre + " lanza un proyectil mágico sobre "
                + objetivo.getNombre() + "!");
        int danio = ataque + (int)(poderMagico * 0.5);
        objetivo.recibirDanio(danio);
    }

    @Override
    public void usarHabilidadEspecial(Entidad objetivo) {
        int costeMana = 40;
        if (mana >= costeMana) {
            mana -= costeMana;
            int danioEspecial = ataque + poderMagico * 2;
            System.out.println("usar habilidadEspecial " + nombre + " desata TORMENTA ARCANA sobre "
                    + objetivo.getNombre() + "! (Mana: " + mana + "/" + manaMaxima + ") usarhabilidadEspecial");
            objetivo.recibirDanio(danioEspecial);
        } else {
            System.out.println("  " + nombre + " no tiene mana suficiente.");
        }
    }

    // Getters exclusivos
    public int getMana()        { return mana; }
    public int getPoderMagico() { return poderMagico; }
}
