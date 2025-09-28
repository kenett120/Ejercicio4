package Main;

import Model.*;
import View.BatallaView;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase principal Main que inicia el juego,
 * crea los jugadores, enemigos y la batalla, y gestiona
 * la interacción del usuario.
 */

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BatallaView view = new BatallaView();

        // Crear inventario inicial
        List<Item> inventarioGuerrero = new ArrayList<>();
        inventarioGuerrero.add(new Item("Poción de Vida", 20));
        inventarioGuerrero.add(new Item("Poción de Fuerza", 10));

        // Crear jugadores
        Guerrero guerrero = new Guerrero("Aragorn", 100, 20, inventarioGuerrero, "Espada", 3);
        Explorador explorador = new Explorador("Legolas", 80, 15, new ArrayList<>());

        List<Jugador> jugadores = new ArrayList<>();
        jugadores.add(guerrero);
        jugadores.add(explorador);

        // Crear enemigos
        Orco orco = new Orco("Orco", 60, 10, 1);
        OrcoJefe orcoJefe = new OrcoJefe("Orco Jefe", 120, 15, 2);
        HechiceroJefe hechicero = new HechiceroJefe("Hechicero Jefe", 100, 18, 2);

        List<Enemigo> enemigos = new ArrayList<>();
        enemigos.add(orco);
        enemigos.add(orcoJefe);
        enemigos.add(hechicero);

        // Crear batalla
        Batalla batalla = new Batalla(jugadores, enemigos);

        // Mostrar estado inicial
        view.mostrarMensaje("¡La batalla comienza!");
        view.mostrarEstadoActual(batalla);

        // Ciclo de turnos
        while (!batalla.batallaTerminada()) {
            // Turnos de jugadores
            for (Jugador jugador : jugadores) {
                if (jugador.isVivo()) {
                    view.mostrarMensaje(jugador.getNombre() + ", elige tu acción: ");
                    view.mostrarMensaje("1. Atacar");
                    view.mostrarMensaje("2. Usar Item");

                    int opcion = scanner.nextInt();
                    if (opcion == 1 && !enemigos.isEmpty()) {
                        Enemigo objetivo = enemigos.get(0);
                        objetivo.recibirDanio(jugador.getAtaque());
                        batalla.registrarAccion(jugador.getNombre() + " atacó a " + objetivo.getNombre());
                    } else if (opcion == 2 && !jugador.getInventario().isEmpty()) {
                        Item item = jugador.getInventario().get(0);
                        jugador.usarItem(item);
                        batalla.registrarAccion(jugador.getNombre() + " usó " + item.getNombre());
                    }
                }
            }

            // Turnos de enemigos
            for (Enemigo enemigo : enemigos) {
                if (enemigo.isVivo() && !jugadores.isEmpty()) {
                    enemigo.tomarTurno(batalla);
                }
            }

            // Mostrar estado
            view.mostrarEstadoActual(batalla);
        }

        // Resultado final
        view.mostrarMensaje("La batalla ha terminado.");
        view.mostrarRegistro(batalla);
    }
}
