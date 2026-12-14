package enemigos;

import entidades.Entidad;

public abstract class Enemigo extends Entidad {
    protected String tipoAmenaza;
    private   int    recompensaExperiencia;  // private: sólo se consulta, no se modifica

    public Enemigo(String nombre, int nivel, int vidaMaxima,
                   int ataque, int defensa,
                   String tipoAmenaza, int recompensaExp) {
        super(nombre, nivel, vidaMaxima, ataque, defensa);
        this.tipoAmenaza           = tipoAmenaza;
        this.recompensaExperiencia = recompensaExp;
    }

    //Suelta la recompensa de experiencia al ser derrotado.
    public void soltarRecompensa() {
        System.out.println(" " + nombre + " ha sido derrotado! "
                + "Otorga " + recompensaExperiencia + " de experiencia.");
    }

    // Getter público para que el sistema de combate pueda leer la recompensa
    public int getRecompensaExperiencia() { return recompensaExperiencia; }
    public String getTipoAmenaza()        { return tipoAmenaza; }
}

