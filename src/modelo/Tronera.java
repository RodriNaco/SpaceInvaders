package modelo;

public class Tronera {
    // Atributos
    private int x, y;           // posición
    private int ancho, alto;    // dimensiones
    private double vida;        // 0.0 a 100.0 (porcentaje)
    
    // Constructor
    public Tronera(int x, int y, int ancho, int alto) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.vida = 100.0;  // empieza con vida completa
    }


    public void recibirImpactoEnemigo() {
        vida -= 5.0;
        if (vida < 0) vida = 0;
    }

    public void recibirImpactoNave() {
        vida -= 10.0;
        if (vida < 0) vida = 0;
    }

    public boolean colisionaCon(int disparoX, int disparoY) {
        return (disparoX >= x && disparoX <= x + ancho) &&
            (disparoY >= y && disparoY <= y + alto);
    }

    public boolean estaDestruida() {
        return vida <= 0;
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
    public double getVida() { return vida; }
    
}
