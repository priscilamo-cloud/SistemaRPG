package enemigos;

import entidades.Entidad;

public class DragonLegendario extends Dragon{
    private boolean faseOscuraActiva;  // private: estado binario solo de esta clase

    public DragonLegendario() {
        super("Smaug el Legendario", 10, 400, 35, 20, 15);
        this.faseOscuraActiva = false;
    }

    //Activar fase oscura si la vida cae por debajo del 25%.
    //En fase oscura el ataque se triplica.
    @Override
    public void atacar(Entidad objetivo) {

        // Verificar activación de fase oscura
        if (!faseOscuraActiva && vida < vidaMaxima * 0.25) {
            faseOscuraActiva = true;
            System.out.println("\n ¡SMAUG ENTRA EN FASE OSCURA! "
                    + "¡Su poder se multiplica!");
        }

        int ataqueReal = faseOscuraActiva ? (int)(ataque * 1.5) : ataque;

        System.out.println("Smaug" + nombre
                + (faseOscuraActiva ? " [FASE OSCURA]" : "")
                + " ataca con furia legendaria a " + objetivo.getNombre() + "!");
        objetivo.recibirDanio(ataqueReal);
    }

    public boolean isFaseOscuraActiva() { return faseOscuraActiva; }
}
