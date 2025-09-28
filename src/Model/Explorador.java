package Model;

import java.util.List;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase Explorador, un tipo de jugador especializado
 * en exploración. Implementa los métodos elegirAccion y tomarTurno
 * atacando a enemigos vivos.
 */

public class Explorador extends Jugador {

    public Explorador(String nombre, int vida, int ataque, List<Item> inventario) {
        super(nombre, vida, ataque, inventario);
    }

    public void explorar() {
        System.out.println(getNombre() + " explora el terreno y gana visión estratégica.");
    }

    @Override
    public String elegirAccion(Batalla batalla) {
        for (Enemigo enemigo : batalla.getEnemigos()) {
            if (enemigo.isVivo()) {
                enemigo.recibirDanio(getAtaque());
                String accion = getNombre() + " atacó a " + enemigo.getNombre();
                batalla.registrarAccion(accion);
                return accion;
            }
        }
        return getNombre() + " no realizó ninguna acción.";
    }

    @Override
    public String tomarTurno(Batalla batalla) {
        return elegirAccion(batalla);
    }
}

