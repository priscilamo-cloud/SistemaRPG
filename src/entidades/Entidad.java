package entidades;

public abstract class Entidad {
    // Atributos
    protected String nombre;
    protected int nivel;
    protected int vida;
    protected int vidaMaxima;
    protected int ataque;
    protected int defensa;

    // Constructor
    public Entidad(String nombre, int nivel, int vidaMaxima, int ataque, int defensa) {
        this.nombre     = nombre;
        this.nivel      = nivel;
        this.vidaMaxima = vidaMaxima;
        this.vida       = vidaMaxima;
        this.ataque     = ataque;
        this.defensa    = defensa;
    }

    //Aplica daño a la entidad descontando su defensa.
    //El daño mínimo real es siempre 1 para evitar ataques nulos.

    public void recibirDanio(int cantidad) {
        int danioReal = Math.max(1, cantidad - this.defensa);
        this.vida -= danioReal;
        if (this.vida < 0) this.vida = 0;
        System.out.println("  " + nombre + " recibe " + danioReal
                + " de daño (defensa: " + defensa + "). Vida restante: " + vida + "/" + vidaMaxima);
    }

    //Devuelve true si la entidad aún tiene vida.
    public boolean estaVivo() {
        return this.vida > 0;
    }

    //Muestra el estado actual en consola.
    public void mostrarEstado() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.printf("│  %-39s│%n", nombre + " [Nv." + nivel + "]");
        System.out.printf("│  Vida: %d/%d  |  ATK: %d  |  DEF: %d%n",
                vida, vidaMaxima, ataque, defensa);
        System.out.println("└─────────────────────────────────────────┘");
    }

    //Muestra el nombre de la entidad.
    public void mostrarNombre() {
        System.out.println("Entidad: " + nombre);
    }

    // Metodo abstracto

    //Cada tipo de entidad define cómo ataca.
    public abstract void atacar(Entidad objetivo);

    //Getters públicos (acceso controlado desde Main/combate)
    public String getNombre()    { return nombre; }
    public int    getNivel()     { return nivel; }
    public int    getVida()      { return vida; }
    public int    getVidaMaxima(){ return vidaMaxima; }
    public int    getAtaque()    { return ataque; }
    public int    getDefensa()   { return defensa; }

    //etters protegidos (solo subclases)
    protected void setVida(int vida)   { this.vida   = Math.max(0, vida); }
    protected void setNivel(int nivel) { this.nivel  = nivel; }
}
