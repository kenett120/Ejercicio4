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
 * Descripción: Clase Guerrero, un tipo de jugador con armas.
 * Implementa los métodos elegirAccion y tomarTurno según la
 * lógica de ataque a enemigos usando su arma.
 */

public class Guerrero extends Jugador {
    private String nombreArma;
    private int cantidadArmas;

    public Guerrero(String nombre, int vida, int ataque, List<Item> inventario, String nombreArma, int cantidadArmas) {
        super(nombre, vida, ataque, inventario);
        this.nombreArma = nombreArma;
        this.cantidadArmas = cantidadArmas;
    }

    public void aplicar(List<Combatiente> objetivos) {
        if (cantidadArmas > 0 && !objetivos.isEmpty()) {
            Combatiente objetivo = objetivos.get(0);
            objetivo.recibirDanio(getAtaque() + 5);
            cantidadArmas--;
        }
    }

    @Override
    public String elegirAccion(Batalla batalla) {
        for (Enemigo enemigo : batalla.getEnemigos()) {
            if (enemigo.isVivo()) {
                aplicar(List.of(enemigo));
                String accion = getNombre() + " atacó a " + enemigo.getNombre() + " con " + nombreArma;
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

