package controlador;

import modelo.Nave;
import modelo.Disparo;
import modelo.Enemigo;
import java.util.ArrayList;

public class Controlador {
    private static Controlador instancia;
    private Nave nave;
    private ArrayList<Disparo> disparos;
    private Enemigo enemigo;
    private boolean enemigoVivo = true;

    private Controlador() {
        nave = new Nave(370, 500);
        disparos = new ArrayList<>();
        enemigo = new Enemigo(100, 100); // posición inicial del enemigo
    }

    public static Controlador getInstancia() {
        if (instancia == null)
            instancia = new Controlador();
        return instancia;
    }

    public void moverNaveIzquierda() { nave.moverIzquierda(); }
    public void moverNaveDerecha()   { nave.moverDerecha(); }
    public void disparar() {
        disparos.add(new Disparo(nave.getX() + 23, nave.getY() - 10));
    }

    public void actualizar() {
        // mover disparos
        for (int i = 0; i < disparos.size(); i++) {
            Disparo d = disparos.get(i);
            d.mover();
            if (d.getY() < 0) disparos.remove(i);
        }

        // mover enemigo
        if (enemigoVivo) enemigo.mover(800);

        // detectar colisión disparo-enemigo
        if (enemigoVivo) {
            for (int i = 0; i < disparos.size(); i++) {
                Disparo d = disparos.get(i);
                if (d.getX() >= enemigo.getX() &&
                    d.getX() <= enemigo.getX() + enemigo.getAncho() &&
                    d.getY() >= enemigo.getY() &&
                    d.getY() <= enemigo.getY() + enemigo.getAlto()) {
                    enemigoVivo = false; // lo destruye
                    disparos.remove(i);
                    break;
                }
            }
        }
    }

    public Nave getNave() { return nave; }
    public ArrayList<Disparo> getDisparos() { return disparos; }
    public Enemigo getEnemigo() { return enemigoVivo ? enemigo : null; }
}
