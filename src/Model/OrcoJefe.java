package Model;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase OrcoJefe, subtipo de Enemigo, que representa
 * un jefe orco con habilidades especiales más poderosas en la batalla.
 */

public class OrcoJefe extends Enemigo {
    public OrcoJefe(String nombre, int vida, int ataque, int dificultad) {
        super(nombre, vida, ataque, dificultad);
    }

    @Override
    public String usarHabilidadEspecial(Combatiente objetivo, Batalla context) {
        int danio = getAtaque() + 10;
        objetivo.recibirDanio(danio);
        String accion = getNombre() + " usa Golpe Poderoso sobre " + objetivo.getNombre() + " causando " + danio + " de daño.";
        context.registrarAccion(accion);
        return accion;
    }
}

