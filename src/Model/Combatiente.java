package Model;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Introducción a la Programación Orientada a Objetos
 * Semestre II, 2025
 * Estudiante: Kenett Ortega
 * Carnet: 25777
 * Fecha: 28/09/2025
 *
 * Descripción: Clase abstracta que representa a un combatiente
 * en la batalla, con atributos de vida, ataque y métodos para
 * tomar turno y recibir daño.
 */

public abstract class Combatiente {
    private String nombre;
    private int vida;
    private int ataque;
    private boolean vivo;

    public Combatiente(String nombre, int vida, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.vivo = true;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public boolean isVivo() {
        return vivo && vida > 0;
    }

    public void recibirDanio(int danio) {
        vida -= danio;
        if (vida <= 0) {
            vivo = false;
            vida = 0;
        }
    }

    @Override
    public String toString() {
        return nombre + " (Vida: " + vida + ", Ataque: " + ataque + ")";
    }

    /**
     * Cada combatiente debe implementar cómo toma su turno.
     * @param batalla La batalla en curso.
     * @return Descripción de la acción realizada.
     */
    public abstract String tomarTurno(Batalla batalla);
}
