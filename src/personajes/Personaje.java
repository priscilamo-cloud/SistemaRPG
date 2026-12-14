package personajes;

import entidades.Entidad;

public abstract class Personaje extends Entidad {

        //Atributos
        protected int    experiencia;
        protected int    energia;
        protected int    energiaMaxima;
        protected String habilidadEspecial;
        private   String[] inventario;  // private: acceso solo a través de usarObjeto()
        private   int    contadorInventario;

        //Constructor
        public Personaje(String nombre, int nivel, int vidaMaxima,
                         int ataque, int defensa,
                         int energiaMaxima, String habilidadEspecial) {
            super(nombre, nivel, vidaMaxima, ataque, defensa);
            this.energiaMaxima    = energiaMaxima;
            this.energia          = energiaMaxima;
            this.habilidadEspecial = habilidadEspecial;
            this.experiencia      = 0;
            this.inventario       = new String[5];
            this.contadorInventario = 0;
            // Agregar pociones de inicio
            agregarObjeto("Poción de vida");
            agregarObjeto("Poción de vida");
        }

        //Metodo abstracto
        public abstract void usarHabilidadEspecial(Entidad objetivo);


        //Agrega un objeto al inventario.
        public void agregarObjeto(String objeto) {
            if (contadorInventario < inventario.length) {
                inventario[contadorInventario++] = objeto;
            }
        }

        //Usa la primera poción disponible en el inventario.
        public void usarObjeto() {
            for (int i = 0; i < contadorInventario; i++) {
                if (inventario[i] != null && inventario[i].equals("Poción de vida")) {
                    int curacion = (int)(vidaMaxima * 0.3);
                    vida = Math.min(vidaMaxima, vida + curacion);
                    System.out.println("  " + nombre + " usa una Poción de vida y recupera "
                            + curacion + " de vida. Vida actual: " + vida);
                    inventario[i] = null;
                    return;
                }
            }
            System.out.println("  " + nombre + " no tiene pociones disponibles.");
        }


         //Sube de nivel cuando la experiencia supera el umbral.
         //Incrementa vida, ataque y defensa en un 10%.

        public void subirNivel() {
            int umbral = nivel * 100;
            if (experiencia >= umbral) {
                nivel++;
                vidaMaxima = (int)(vidaMaxima * 1.10);
                vida       = vidaMaxima;
                ataque     = (int)(ataque    * 1.10);
                defensa    = (int)(defensa   * 1.10);
                energiaMaxima = (int)(energiaMaxima * 1.10);
                energia    = energiaMaxima;
                System.out.println("\n  *** ¡" + nombre + " sube al nivel " + nivel + "! ***");
                System.out.println("  VidaMax: " + vidaMaxima + " | ATK: " + ataque
                        + " | DEF: " + defensa);
            }
        }

        //Gana experiencia y revisa si puede subir de nivel.
        public void ganarExperiencia(int cantidad) {
            experiencia += cantidad;
            System.out.println("  " + nombre + " gana " + cantidad
                    + " de experiencia. (Total: " + experiencia + ")");
            subirNivel();
        }

        //Getters públicos
        public int    getExperiencia()   { return experiencia; }
        public int    getEnergia()       { return energia; }
        public String getHabilidad()     { return habilidadEspecial; }

        @Override
        public void mostrarEstado() {
            super.mostrarEstado();
            System.out.printf("│  Energía: %d/%d  |  Exp: %d%n",
                    energia, energiaMaxima, experiencia);
       }
}
