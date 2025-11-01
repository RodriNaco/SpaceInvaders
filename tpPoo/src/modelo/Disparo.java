package modelo;

public class Disparo {
    private int x, y;
    private int velocidad = 8;

    public Disparo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void mover() { y -= velocidad; }

    public int getX() { return x; }
    public int getY() { return y; }
}
