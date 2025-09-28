package Model;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase HechiceroJefe, subtipo de Enemigo, con
 * habilidades mágicas especiales que afectan a los jugadores
 * durante la batalla.
 */

public class HechiceroJefe extends Enemigo {
    public HechiceroJefe(String nombre, int vida, int ataque, int dificultad) {
        super(nombre, vida, ataque, dificultad);
    }

    @Override
    public String usarHabilidadEspecial(Combatiente objetivo, Batalla context) {
        int danio = getAtaque() + 15;
        objetivo.recibirDanio(danio);
        String accion = getNombre() + " lanza Hechizo sobre " + objetivo.getNombre() + " causando " + danio + " de daño.";
        context.registrarAccion(accion);
        return accion;
    }
}



