package Model;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase Enemigo, que hereda de Combatiente.
 * Incluye atributos de dificultad y habilidades especiales
 * que puede usar durante la batalla.
 */

public abstract class Enemigo extends Combatiente {
    private int dificultad;

    public Enemigo(String nombre, int vida, int ataque, int dificultad) {
        super(nombre, vida, ataque);
        this.dificultad = dificultad;
    }

    public int getDificultad() {
        return dificultad;
    }

    public void setDificultad(int d) {
        this.dificultad = d;
    }

    /**
     * Habilidad especial que el enemigo puede usar.
     * Devuelve descripción.
     */
    public abstract String usarHabilidadEspecial(Combatiente objetivo, Batalla context);

    @Override
    public String tomarTurno(Batalla context) {
        Jugador objetivo = context.getJugadores().stream().filter(Jugador::isVivo).findFirst().orElse(null);
        if (objetivo == null) return getNombre() + " no tiene objetivo.";
        objetivo.recibirDanio(getAtaque());
        String accion = getNombre() + " ataca a " + objetivo.getNombre() + " causando " + getAtaque() + " de daño.";
        context.registrarAccion(accion);
        return accion;
    }
}



