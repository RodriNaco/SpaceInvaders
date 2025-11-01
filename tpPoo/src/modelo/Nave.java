package modelo;

public class Nave {
    private int x, y;
    private int velocidad;

    public Nave(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocidad = 5;
    }

    public void moverIzquierda() { if (x > 0) x -= velocidad; }
    public void moverDerecha() { if (x < 750) x += velocidad; }

    public int getX() { return x; }
    public int getY() { return y; }
}
