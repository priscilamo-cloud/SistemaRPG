package personajes;

import entidades.Entidad;

public class MagoDeHielo extends Mago{
    private int temperaturaCongelacion;  // private: única de esta clase
    private int turnosCongelado;

    public MagoDeHielo(String nombre) {
        super(nombre);
        this.vidaMaxima  = 90;
        this.vida        = 90;
        this.ataque      = 14;
        this.habilidadEspecial = "Ventisca Glacial";
        this.temperaturaCongelacion = 3;
        this.turnosCongelado = 0;
        System.out.println(" MagoDeHielo listo para el combate\"" + nombre + "\" listo para el combate.");
    }

    //Ataque con escarcha que reduce temporalmente la defensa del objetivo.
    @Override
    public void atacar(Entidad objetivo) {
        System.out.println("MagoDeHielo" + nombre + " lanza una Escarcha sobre"
                + objetivo.getNombre() + " y reduce su defensa!");

        // Congelar: reduce defensa del objetivo directamente
        int defOriginal = objetivo.getDefensa();
        int reduccion   = Math.min(temperaturaCongelacion, defOriginal);

        // Aplica daño extra sobre la defensa reducida
        objetivo.recibirDanio(ataque + reduccion);
    }

    //Ventisca Glacial: daño masivo en área con efecto de congelación.
    @Override
    public void usarHabilidadEspecial(Entidad objetivo) {
        System.out.println("usarHabilidadEspecial" + nombre
                + " desata una VENTISCA GLACIAL sobre " + objetivo.getNombre()
                + "! ¡El enemigo queda congelado! ");
        turnosCongelado = 2;
        objetivo.recibirDanio(ataque * 3);
    }

    public int getTurnosCongelado() { return turnosCongelado; }
}
