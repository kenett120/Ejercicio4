package Model;

import java.util.ArrayList;
import java.util.List;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase Batalla que gestiona la interacción entre
 * jugadores y enemigos. Mantiene la lista de participantes y
 * el registro de acciones durante la batalla por turnos.
 */

public class Batalla {
    private List<Jugador> jugadores;
    private List<Enemigo> enemigos;
    private List<String> registroAcciones;

    public Batalla(List<Jugador> jugadores, List<Enemigo> enemigos) {
        this.jugadores = jugadores;
        this.enemigos = enemigos;
        this.registroAcciones = new ArrayList<>();
    }

    public void registrarAccion(String accion) {
        registroAcciones.add(accion);
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public List<Enemigo> getEnemigos() {
        return enemigos;
    }

    public List<String> getRegistroAcciones() {
        return registroAcciones;
    }

    /**
     * Indica si la batalla ha terminado.
     * @return true si todos los jugadores o todos los enemigos han caído.
     */
    public boolean batallaTerminada() {
        boolean jugadoresVivos = jugadores.stream().anyMatch(Jugador::isVivo);
        boolean enemigosVivos = enemigos.stream().anyMatch(Enemigo::isVivo);
        return !(jugadoresVivos && enemigosVivos);
    }
}
