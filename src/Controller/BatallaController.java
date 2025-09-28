package Controller;

import Model.Batalla;
import Model.Jugador;
import Model.Enemigo;

import java.util.List;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 * Descripción: Controlador de la batalla. Se encarga de manejar
 * el flujo de turnos entre jugadores y enemigos, y registrar acciones.
 */

public class BatallaController {

    private Batalla batalla;

    public BatallaController(Batalla batalla) {
        this.batalla = batalla;
    }

    /**
     * Ejecuta un turno completo: jugadores primero, luego enemigos.
     */
    public void ejecutarTurno() {
        // Turnos de jugadores
        List<Jugador> jugadores = batalla.getJugadores();
        List<Enemigo> enemigos = batalla.getEnemigos();

        for (Jugador jugador : jugadores) {
            if (jugador.isVivo()) {
                jugador.tomarTurno(batalla);
            }
        }

        // Turnos de enemigos
        for (Enemigo enemigo : enemigos) {
            if (enemigo.isVivo()) {
                enemigo.tomarTurno(batalla);
            }
        }
    }

    /**
     * Verifica si la batalla ha terminado.
     * @return true si todos los jugadores o todos los enemigos han caído.
     */
    public boolean batallaTerminada() {
        return batalla.batallaTerminada();
    }
}
