package controlador;

import modelo.Nave;
import modelo.Disparo;
import modelo.Enemigo;
import java.util.ArrayList;
import modelo.Tronera;

public class Controlador {
    private static Controlador instancia;
    private Nave nave;
    private ArrayList<Disparo> disparos;
    private ArrayList<Enemigo> enemigos;
    private ArrayList<Tronera> troneras;

    private Controlador() {
        nave = new Nave(370, 500);
        disparos = new ArrayList<>();
        
        // Crear matriz de enemigos 3 filas x 5 columnas
        enemigos = new ArrayList<>();
        int filas = 3;
        int columnas = 5;
        int espacioEntreEnemigos = 60;
        int iniciox = 100;
        int inicioy = 50;

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                int x = iniciox + (columna * espacioEntreEnemigos);
                int y = inicioy + (fila * espacioEntreEnemigos);
                enemigos.add(new Enemigo(x, y));
    }
}

        troneras = new ArrayList<>();
        int anchoPantalla = 800;
        int anchoTronera = 60;  // podés ajustar
        int altoTronera = 40;   // podés ajustar
        int espacioTotal = anchoPantalla - (4 * anchoTronera);
        int espacioEntre = espacioTotal / 5;  // 5 espacios (antes, entre, y después)
        for (int i = 0; i < 4; i++) {
            int x = espacioEntre + i * (anchoTronera + espacioEntre);
            int y = 380;  // altura fija, ajustá según necesites
            troneras.add(new Tronera(x, y, anchoTronera, altoTronera));
        }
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

        // mover enemigos
        for (int i = 0; i < enemigos.size(); i++) {
            Enemigo e = enemigos.get(i);
            e.mover(800);
        }

        // detectar colisión disparo-enemigo
        for (int i = 0; i < disparos.size(); i++) {
            Disparo d = disparos.get(i);
            boolean impacto = false;
            
            for (int j = 0; j < enemigos.size(); j++) {
                Enemigo e = enemigos.get(j);
                if (d.getX() >= e.getX() &&
                    d.getX() <= e.getX() + e.getAncho() &&
                    d.getY() >= e.getY() &&
                    d.getY() <= e.getY() + e.getAlto()) {
                    enemigos.remove(j);  // destruye el enemigo
                    disparos.remove(i);  // destruye el disparo
                    impacto = true;
                    break;
                }
            }
            
            if (impacto) break;
        }

        // detectar colisión disparo-tronera
        for (int i = 0; i < disparos.size(); i++) {
            Disparo d = disparos.get(i);
            boolean impacto = false;
            
            for (Tronera t : troneras) {
                if (!t.estaDestruida() && t.colisionaCon(d.getX(), d.getY())) {
                    t.recibirImpactoNave();
                    disparos.remove(i);
                    impacto = true;
                    break;
                }
            }
            
            if (impacto) break;
        }
    }

    

    public Nave getNave() { return nave; }
    public ArrayList<Disparo> getDisparos() { return disparos; }
    public ArrayList<Enemigo> getEnemigos() { return enemigos; }
    public ArrayList<Tronera> getTroneras() { return troneras; }
}
