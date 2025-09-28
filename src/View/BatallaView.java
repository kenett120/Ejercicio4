package View;

import Model.Batalla;
import Model.Enemigo;
import Model.Jugador;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase BatallaView que se encarga de mostrar los
 * mensajes al usuario, el estado actual de la batalla y el
 * registro de acciones.
 */

public class BatallaView {

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarEstadoActual(Batalla batalla) {
        System.out.println("\n--- Estado Actual ---");
        System.out.println("Jugadores:");
        for (Jugador j : batalla.getJugadores()) {
            System.out.println(j);
        }
        System.out.println("Enemigos:");
        for (Enemigo e : batalla.getEnemigos()) {
            System.out.println(e);
        }
        System.out.println("--------------------\n");
    }

    public void mostrarRegistro(Batalla batalla) {
        System.out.println("\n--- Registro de Acciones ---");
        for (String accion : batalla.getRegistroAcciones()) {
            System.out.println(accion);
        }
    }
}
